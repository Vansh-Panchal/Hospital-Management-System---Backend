package com.org.hospital_management.service;

import com.org.hospital_management.dto.LoginRequest;
import com.org.hospital_management.dto.LoginResponse;

public interface AuthenticationService {

    LoginResponse login(LoginRequest request);
}
