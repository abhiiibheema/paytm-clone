package com.abhi.paytm.service;

import com.abhi.paytm.dto.AuthResponse;
import com.abhi.paytm.dto.SignInRequest;
import com.abhi.paytm.dto.SignUpRequest;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    AuthResponse signIn(SignInRequest user);

    AuthResponse signUp(SignUpRequest user);
}
