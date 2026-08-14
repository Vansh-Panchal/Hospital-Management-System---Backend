package com.org.hospital_management;

import com.org.hospital_management.auth.dto.*;
import com.org.hospital_management.auth.entity.User;
import com.org.hospital_management.auth.repository.UserRepository;
import com.org.hospital_management.auth.service.AuthenticationService;
import com.org.hospital_management.auth.service.AuthenticationServiceImpl;
import com.org.hospital_management.auth.service.MailService;
import com.org.hospital_management.exception.InvalidCredentialException;
import com.org.hospital_management.exception.InvalidPasswordException;
import com.org.hospital_management.exception.PasswordMismatchException;
import com.org.hospital_management.exception.UserNotFoundException;
import com.org.hospital_management.exception.ResourceNotFoundException;
import com.org.hospital_management.security.JwtService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class AuthenticationServiceImplTest {
    @Mock
    AuthenticationManager authenticationManager;
    @Mock
    UserDetailsService userDetailsService;
    @Mock
    JwtService jwtService;
    @Mock
    UserRepository userRepository;
    @Mock
    PasswordEncoder passwordEncoder;
    @Mock
    MailService mailService;
    @InjectMocks
    AuthenticationServiceImpl authenticationService;

    @Test
    void shouldLoginSuccessfully() {
        LoginRequest request = new LoginRequest();
        request.setEmail("admin@gmail.com");
        request.setPassword("admin@123");

        UserDetails userDetails = mock(UserDetails.class);

        when(userDetailsService.loadUserByUsername("admin@gmail.com"))
                .thenReturn(userDetails);

        when(jwtService.generateToken(userDetails))
                .thenReturn("jwt-token");

        LoginResponse response = authenticationService.login(request);

        assertNotNull(response);
        assertEquals("jwt-token", response.getToken());

        verify(authenticationManager)
                .authenticate(any(UsernamePasswordAuthenticationToken.class));

        verify(userDetailsService)
                .loadUserByUsername("admin@gmail.com");

        verify(jwtService)
                .generateToken(userDetails);
    }
    public void changePassword(
            ChangePasswordRequest request,
            String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new ResourceNotFoundException("User not found"));

        // 1. Check old password
        if (!passwordEncoder.matches(
                request.getOldPassword(),
                user.getPassword())) {

            throw new InvalidPasswordException(
                    "Old password is incorrect");
        }

        // 2. Check new password is different from old password
        if (passwordEncoder.matches(
                request.getNewPassword(),
                user.getPassword())) {

            throw new InvalidPasswordException(
                    "New Password must be different from previous");
        }

        // 3. Check confirmation password
        if (!request.getNewPassword().equals(
                request.getConfirmPassword())) {

            throw new PasswordMismatchException(
                    "New password and confirm password do not match");
        }

        // 4. Encode new password
        user.setPassword(
                passwordEncoder.encode(request.getNewPassword())
        );

        // 5. Save
        userRepository.save(user);
    }
    @Test
    void shouldThrowUserNotFound()
    {
        ChangePasswordRequest request = new ChangePasswordRequest();
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class,()->authenticationService.changePassword(request,"admin@gmail.com"));

    }
    @Test
    void shouldThrowInvalidPasswordForWrongOldPassword()
    {
        ChangePasswordRequest request = new ChangePasswordRequest();
        request.setOldPassword("wrong");
        User user = new User();
        user.setPassword("encoded");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("wrong","encoded")).thenReturn(false);
        assertThrows(InvalidPasswordException.class,()->authenticationService.changePassword(request,"admin@gmail.com"));
    }
    @Test
    void shouldThrowPasswordMismatch()
    {
        ChangePasswordRequest request = new ChangePasswordRequest();
        request.setOldPassword("old");
        request.setNewPassword("new");
        request.setConfirmPassword("different");
        User user = new User();
        user.setPassword("encoded");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("old","encoded")).thenReturn(true);
        assertThrows(PasswordMismatchException.class,()->authenticationService.changePassword(request,"admin@gmail.com"));
    }
    @Test
    void shouldGenerateResetToken() {
        ForgotPasswordRequest request = new ForgotPasswordRequest();
        request.setEmail("admin@gmail.com");

        User user = new User();
        user.setEmail("admin@gmail.com");

        when(userRepository.findByEmail(anyString()))
                .thenReturn(Optional.of(user));

        authenticationService.forgotPassword(request);

        assertNotNull(user.getResetPasswordToken());
        assertNotNull(user.getResetPasswordExpiry());

        verify(userRepository).save(user);

        verify(mailService)
                .sendForgotPasswordEmail(
                        eq("admin@gmail.com"),
                        anyString()
                );
    }
    @Test
    void shouldThrowUserNotFoundForForgotPassword()
    {
        ForgotPasswordRequest request = new ForgotPasswordRequest();
        request.setEmail("abc@gmail.com");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        assertThrows(UserNotFoundException.class,()->authenticationService.forgotPassword(request));
    }
    @Test
    void shouldResetpasswordSuccessfully() {
        ResetPasswordRequest request = new ResetPasswordRequest();

        request.setToken("token");
        request.setNewPassword("new@123");

        User user = new User();

        user.setResetPasswordToken("token");
        user.setResetPasswordExpiry(
                LocalDateTime.now().plusMinutes(10)
        );

        when(userRepository.findByResetPasswordToken("token"))
                .thenReturn(Optional.of(user));

        when(passwordEncoder.encode("new@123"))
                .thenReturn("encoded");

        authenticationService.resetPassword(request);

        assertNull(user.getResetPasswordToken());
        assertNull(user.getResetPasswordExpiry());

        verify(userRepository).save(user);
    }
    @Test
    void shouldThrowInvalidPassword()
    {
        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setToken("wrong");
        when(userRepository.findByResetPasswordToken(anyString())).thenReturn(Optional.empty());
        assertThrows(InvalidCredentialException.class,()-> authenticationService.resetPassword(request));
    }
    @Test
    void shouldThrowExpireToken()
    {
        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setToken("token");
        User user = new User();
        user.setResetPasswordExpiry(LocalDateTime.now().minusMinutes(1));
        when(userRepository.findByResetPasswordToken(anyString())).thenReturn(Optional.of(user));
        assertThrows(InvalidCredentialException.class,()->authenticationService.resetPassword(request));
    }
}
