package com.org.hospital_management.auth.service;

import com.org.hospital_management.auth.dto.ChangePasswordRequest;
import com.org.hospital_management.auth.dto.LoginRequest;
import com.org.hospital_management.auth.dto.LoginResponse;
import org.springframework.stereotype.Service;


public interface AuthenticationService {

    LoginResponse login(LoginRequest request);
    void changePassword(ChangePasswordRequest request, String email);
}
