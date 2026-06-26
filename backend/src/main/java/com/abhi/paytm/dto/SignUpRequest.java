package com.abhi.paytm.dto;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;


public class SignUpRequest {

    @NotBlank(message = "{field.required}")
    private String firstName;

    @NotBlank(message = "{field.required")
    private String lastName;

    @Email(message = "{email.invalid}")
    @NotBlank(message = "{field.required")
    private String email;

    @NotBlank(message = "{field.required")
    @Size(min = 4, max = 10,  message = "{password.size}")
    private String password;
}
