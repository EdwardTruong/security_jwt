package com.example.security.security_jwt.application.rest;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.security.security_jwt.application.security.config.JwtUtil;
import com.example.security.security_jwt.application.security.model.JwtResponse;
import com.example.security.security_jwt.application.security.model.LoginDto;

import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@RestController
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class AuthRestController implements AuthController {

    AuthenticationManager authenticationManager;
    JwtUtil jwtUtil;

    public ResponseEntity<JwtResponse> login(@RequestBody LoginDto loginDto) {
        String email = loginDto.getEmail();
        String password = loginDto.getPassword();
        authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(email, password));
        String token = jwtUtil.generateToken(email);
        return ResponseEntity.ok(new JwtResponse(token));
    }
}
