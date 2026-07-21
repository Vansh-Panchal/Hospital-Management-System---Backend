package com.org.hospital_management.auth.controller;

import com.org.hospital_management.auth.dto.ChangePasswordRequest;
import com.org.hospital_management.auth.dto.LoginRequest;
import com.org.hospital_management.auth.dto.LoginResponse;
import com.org.hospital_management.auth.dto.RegisterRequestDto;
import com.org.hospital_management.auth.service.AuthenticationService;
import com.org.hospital_management.auth.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;
    private final AuthenticationService authenticationService;

    public AuthController(UserService userService ,  AuthenticationService authenticationService) {
        this.userService = userService;
        this.authenticationService = authenticationService;
    }
    @PostMapping("/register")
    public ResponseEntity<String> registration(
            @RequestBody RegisterRequestDto request
            )
    {
        userService.register(request);

        return new ResponseEntity<>("User Registered Successfully", HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request){

        LoginResponse response = authenticationService.login(request);

        return ResponseEntity.ok(response);
    }

    @PutMapping("/change-password")
    public ResponseEntity<String> changePassword(
            @Valid @RequestBody ChangePasswordRequest request, Authentication authentication)
    {
        authenticationService.changePassword(request, authentication.getName());
        return ResponseEntity.ok("Password Changed Successfully");
    }
}
