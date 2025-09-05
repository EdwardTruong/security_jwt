package com.example.security.security_jwt.application.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import com.example.security.security_jwt.application.security.model.JwtResponse;
import com.example.security.security_jwt.application.security.model.LoginDto;


@RequestMapping("/api/auth")
public interface AuthController {

    @PostMapping("/login")
    ResponseEntity<JwtResponse> login(@RequestBody LoginDto loginDto);
}
