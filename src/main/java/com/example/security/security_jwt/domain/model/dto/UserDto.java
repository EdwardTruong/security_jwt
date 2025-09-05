package com.example.security.security_jwt.domain.model.dto;

import java.util.List;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserDto {
    private Long id;
    private String username;
    private String email;
    private String fullname;
    private List<String> roleName;
    private List<Long> roleIds;

}
