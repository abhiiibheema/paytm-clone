package com.abhi.paytm.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class SignInRequest {

    @Email(message = "{email.invalid}")
    @NotBlank(message = "{field.required")
    private String email;


    @NotBlank(message = "{field.required")
    @Size(min = 4, max = 10,  message = "{password.size}")
    private String password;
}
