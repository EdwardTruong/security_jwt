package com.example.security.security_jwt.domain.service.user;

import java.util.Optional;
import com.example.security.security_jwt.domain.model.dto.UserDto;

public interface UserService {
    Optional<UserDto> getUserById(Long id);
}
