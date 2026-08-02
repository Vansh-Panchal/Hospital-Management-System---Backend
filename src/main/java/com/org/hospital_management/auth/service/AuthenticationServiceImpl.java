package com.org.hospital_management.auth.service;

import com.org.hospital_management.auth.dto.*;
import com.org.hospital_management.auth.entity.User;
import com.org.hospital_management.auth.repository.UserRepository;
import com.org.hospital_management.exception.*;
import com.org.hospital_management.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;


@Service
public class AuthenticationServiceImpl implements AuthenticationService{

    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtService jwtService;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final MailService mailService;

    public AuthenticationServiceImpl(AuthenticationManager authenticationManager,
            UserDetailsService userDetailsService, JwtService jwtService,
            UserRepository userRepository, PasswordEncoder passwordEncoder, MailService mailService) {
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtService = jwtService;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.mailService = mailService;
    }

    public LoginResponse login(LoginRequest request){

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getEmail(),
                        request.getPassword()
                )
        );

        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());

        String token = jwtService.generateToken(userDetails);

        return new LoginResponse(token);
    }

    @Override
    public void changePassword(ChangePasswordRequest request, String email) {

        User user = userRepository.findByEmail(email).orElseThrow(()->
                new ResourceNotFoundException("User not found with email"));
        // to check old password
        if(!passwordEncoder.matches(request.getOldPassword(), user.getPassword()))
            throw new InvalidPasswordException("Old Password is incorrect");
        // matches new password with confirm password
        if(!request.getNewPassword().equals(request.getConfirmPassword()))
            throw new PasswordMismatchException(("New Password and confirm password do not matches"));
        // prevent use of old password
        if(!passwordEncoder.matches(request.getNewPassword(), user.getPassword()))
            throw new InvalidPasswordException("New Password must be different from previous");

        user.setPassword(passwordEncoder.encode(request.getNewPassword()));
        userRepository.save(user);
    }
    @Override
    public void forgotPassword(ForgotPasswordRequest request) {

        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() ->
                        new UserNotFoundException("User not found"));

        String token = UUID.randomUUID().toString();

        user.setResetPasswordToken(token);

        user.setResetPasswordExpiry(
                LocalDateTime.now().plusMinutes(15));

        userRepository.save(user);

        mailService.sendForgotPasswordEmail(
                user.getEmail(),
                token);
    }
    @Override
    public void resetPassword(ResetPasswordRequest request) {

        User user = userRepository
                .findByResetPasswordToken(request.getToken())
                .orElseThrow(() ->
                        new InvalidCredentialException(
                                "Invalid token"));

        if (user.getResetPasswordExpiry().isBefore(LocalDateTime.now())) {

            throw new InvalidCredentialException(
                    "Token expired");
        }

        user.setPassword(
                passwordEncoder.encode(request.getNewPassword()));

        user.setResetPasswordToken(null);

        user.setResetPasswordExpiry(null);

        userRepository.save(user);
    }
}
