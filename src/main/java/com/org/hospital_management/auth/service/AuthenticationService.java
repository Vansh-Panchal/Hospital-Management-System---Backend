package com.org.hospital_management.auth.service;

import com.org.hospital_management.auth.dto.*;
import org.springframework.stereotype.Service;


public interface AuthenticationService {

    LoginResponse login(LoginRequest request);
    void changePassword(ChangePasswordRequest request, String email);
    void forgotPassword(ForgotPasswordRequest request);

    void resetPassword(ResetPasswordRequest request);
}
