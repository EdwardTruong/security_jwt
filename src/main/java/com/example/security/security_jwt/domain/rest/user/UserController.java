package com.example.security.security_jwt.domain.rest.user;

import org.springframework.web.bind.annotation.RequestMapping;

@RequestMapping("/api/users")
public interface UserController {
    void createUser();

    void getUserById(Long id);

    void updateUser(Long id);

    void deleteUser(Long id);
}
