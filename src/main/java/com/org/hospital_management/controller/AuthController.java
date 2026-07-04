package com.org.hospital_management.controller;

import com.org.hospital_management.dto.RegisterRequestDto;
import com.org.hospital_management.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth/")
public class AuthController {

    private final UserService userService;

    public AuthController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("register")
    public ResponseEntity<String> registration(
            @RequestBody RegisterRequestDto request
            )
    {
        userService.register(request);

        return new ResponseEntity<>("User Registered Successfully", HttpStatus.CREATED);
    }
}
