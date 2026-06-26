package com.abhi.paytm.service.impl;

import com.abhi.paytm.dto.AuthResponse;
import com.abhi.paytm.dto.SignInRequest;
import com.abhi.paytm.dto.SignUpRequest;
import com.abhi.paytm.exception.EmailAlreadyExistsException;
import com.abhi.paytm.exception.EmailNotRegisteredException;
import com.abhi.paytm.exception.WrongCredentialsException;
import com.abhi.paytm.mapper.UserMapper;
import com.abhi.paytm.model.User;
import com.abhi.paytm.respository.UserRepository;
import com.abhi.paytm.security.JwtUtil;
import com.abhi.paytm.service.UserService;
import lombok.RequiredArgsConstructor;
import org.mapstruct.factory.Mappers;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Map;


@Component
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    private final UserMapper userMapper;

    private final JwtUtil jwtUtil;

    @Override
    public AuthResponse signIn(SignInRequest userRequest) {
        User user = userRepository.findByEmail(userRequest.getEmail()).orElseThrow(() -> new EmailNotRegisteredException("email does not exist signUp")
        );


        boolean validPassword = passwordEncoder.matches(userRequest.getPassword(), user.getPassword());


        if(!validPassword){
            throw new WrongCredentialsException("password does not match");
        }

        return new AuthResponse(jwtUtil.generateToken(user.getEmail()), Map.of("msg", "user authenticated"));

    }

    @Override
    public AuthResponse signUp(SignUpRequest userReq) {
        User user = userMapper.mapSignUpRequesttoUser(userReq);


        if(userRepository.existsByEmail(user.getEmail())){
            throw new EmailAlreadyExistsException("user email already exist");
        }

        user.setPassword(passwordEncoder.encode(user.getPassword()));

        userRepository.save(user);

        return new AuthResponse(jwtUtil.generateToken(user.getEmail()), Map.of("msg" , "user created successfully"));
    }
}
