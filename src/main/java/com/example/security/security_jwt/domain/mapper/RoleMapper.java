package com.example.security.security_jwt.domain.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import com.example.security.security_jwt.domain.model.Role;
import com.example.security.security_jwt.domain.model.dto.RoleDto;

@Mapper(componentModel = "spring")
public interface RoleMapper {

    @Mapping(target = "id", source = "role.id")
    @Mapping(target = "name", source = "role.name")
    RoleDto toDto(Role role);

    Role toEntity(RoleDto roleDto);

    @Mapping(target = "id", ignore = true) // Giữ nguyên id hiện tại
    void updateRoleFromDto(RoleDto roleDto, @MappingTarget Role role);

}
