package com.abhi.paytm.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.util.Map;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String token;

    private Map<String, String> message;
}
