package com.org.hospital_management.auth.service;

import com.org.hospital_management.auth.dto.RegisterRequestDto;
import org.springframework.stereotype.Service;

@Service
public interface UserService {

    public void register(RegisterRequestDto request);
}
