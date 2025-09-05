package com.example.security.security_jwt.domain.service.user;

import java.io.Serial;
import java.io.Serializable;
import java.util.Optional;
import org.springframework.stereotype.Service;
import com.example.security.security_jwt.domain.mapper.UserMapper;
import com.example.security.security_jwt.domain.model.User;
import com.example.security.security_jwt.domain.model.dto.UserDto;
import com.example.security.security_jwt.domain.repo.UserRepository;
import com.example.security.security_jwt.exception.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

@Service
@FieldDefaults(level = lombok.AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    @Serial
    private static final long serialVersionUID = 1L;

    UserRepository userRepository;
    UserMapper userMapper;

    @Override
    public Optional<UserDto> getUserById(Long id) {
        Optional<User> user = userRepository.findById(id);
        if (user.isPresent()) {
            UserDto userDto = userMapper.toDTO(user.get());
            return Optional.of(userDto);
        }
        throw new EntityNotFoundException(User.class, id);
    }

}

