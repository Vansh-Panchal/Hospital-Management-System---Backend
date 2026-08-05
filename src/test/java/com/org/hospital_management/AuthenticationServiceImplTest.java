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
    void shouldLoginSuccessfully()
    {
        LoginRequest request = new LoginRequest();
        request.setEmail("admin@gmail.com");
        request.setPassword("admin@123");

        UserDetails userDetails = mock(UserDetails.class);
        when(userDetailsService.loadUserByUsername("admin@gmail.com")).thenReturn(userDetails);
        when(jwtService.generateToken(userDetails)).thenReturn("jwt-token");

        LoginResponse response = authenticationService.login(request);
        assertNotNull(response);
        assertEquals("jwt-token",response.getToken());
        verify(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)));
        verify(userDetailsService.loadUserByUsername("admin@gmail.com"));
        verify(jwtService.generateToken(userDetails));
    }
    @Test
    void changepasswordSuccessfully()
    {
        ChangePasswordRequest request = new ChangePasswordRequest();
        request.setOldPassword("old@123");
        request.setNewPassword("new@123");
        request.setConfirmPassword("new@123");

        User user = new User();
        user.setPassword("encodedold");

        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        when(passwordEncoder.matches("old@123","encodedold")).thenReturn(true);
        when(passwordEncoder.matches("new@123","encodedold")).thenReturn(false);
        when(passwordEncoder.encode("new@123")).thenReturn("encodednew");
        authenticationService.changePassword(request,"admin@gmail.com");
        verify(userRepository.save(user));
        assertEquals("encodednew",user.getPassword());
    }
    @Test
    void shouldThrowUserNotFound()
    {
        ChangePasswordRequest request = new ChangePasswordRequest();
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.empty());
        assertThrows(UserNotFoundException.class,()->authenticationService.changePassword(request,"admin@gmail.com"));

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
    void shouldGenerateResetToken()
    {
        ForgotPasswordRequest request = new ForgotPasswordRequest();
        request.setEmail("admin@gmail.com");

        User user = new User();
        user.setEmail("admin@gmail.com");
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(user));
        authenticationService.forgotPassword(request);
        assertNotNull(user.getResetPasswordToken());
        assertNotNull(user.getResetPasswordExpiry());
        verify(userRepository.save(user));
        verify(mailService).sendForgotPasswordEmail(eq("admin@gmail.com"),anyString());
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
    void shouldResetpasswordSuccessfully()
    {
        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setToken("token");
        request.setNewPassword("new@123");

        User user = new User();
        user.setResetPasswordToken("token");
        user.setResetPasswordExpiry(LocalDateTime.now().plusMinutes(10));
        when(userRepository.findByResetPasswordToken("token")).thenReturn(Optional.of(user));
        when(passwordEncoder.encode("new@123")).thenReturn("encoded");
        authenticationService.resetPassword(request);
        assertNotNull(user.getResetPasswordToken());
        assertNotNull(user.getResetPasswordExpiry());
        verify(userRepository).save(user);
    }
    @Test
    void shouldThrowInvalidPassword()
    {
        ResetPasswordRequest request = new ResetPasswordRequest();
        request.setToken("wrong");
        when(userRepository.findByResetPasswordToken(anyString())).thenReturn(Optional.empty());
        assertThrows(InvalidPasswordException.class,()-> authenticationService.resetPassword(request));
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
