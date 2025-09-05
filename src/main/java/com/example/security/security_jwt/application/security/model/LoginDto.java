package com.example.security.security_jwt.application.security.model;

import lombok.Data;

@Data
public class LoginDto {
    private String email;
    private String password;

}
