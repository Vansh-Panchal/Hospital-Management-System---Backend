package com.org.hospital_management.service;

import com.org.hospital_management.auth.dto.LoginRequest;
import com.org.hospital_management.auth.dto.LoginResponse;

public interface AuthenticationService {

    LoginResponse login(LoginRequest request);
}
