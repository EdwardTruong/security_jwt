package com.example.security.security_jwt.domain.mapper;

import java.util.List;

import java.util.stream.Collectors;

import org.mapstruct.AfterMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.Named;

import com.example.security.security_jwt.domain.model.Role;
import com.example.security.security_jwt.domain.model.User;
import com.example.security.security_jwt.domain.model.dto.UserDto;

@Mapper(componentModel = "spring")
public interface UserMapper {

    // Entity -> DTO
    @Mapping(target = "roleName", source = "user", qualifiedByName = "mapRoleNames")
    @Mapping(target = "roleIds", source = "user", qualifiedByName = "mapRoleIds")
    UserDto toDTO(User user);

    // Helpers: Entity -> DTO
    @Named("mapRoleNames")
    default List<String> getRoleNames(User user) {
        if (user == null || user.getRoles() == null)
            return List.of();
        return user.getRoles().stream().map(Role::getName).collect(Collectors.toList());
    }

    @Named("mapRoleIds")
    default List<Long> getRoleIds(User user) {
        if (user == null || user.getRoles() == null)
            return List.of();
        return user.getRoles().stream().map(Role::getId).collect(Collectors.toList());
    }

    // DTO -> Entity
    @Mapping(target = "roles", source = "roleIds", qualifiedByName = "mapRoleIdsToRoles")
    User toEntity(UserDto userDto);

    // Helpers: DTO -> Entity
    @Named("mapRoleIdsToRoles")
    default List<Role> mapRoleIdsToRoles(List<Long> roleIds) {
        if (roleIds == null)
            return List.of();
        return roleIds.stream().map(id -> {
            Role role = new Role();
            role.setId(id); // chỉ set id, không cần load full entity
            return role;
        }).collect(Collectors.toList());
    }

    // Update User từ UserDto (không override id)
    @Mapping(target = "id", ignore = true)
    void updateUserFromDto(UserDto userDto, @MappingTarget User user);

    @AfterMapping
    default void afterUpdateUserFromDto(UserDto userDto, @MappingTarget User user) {
        // Ví dụ: Nếu một trường trong DTO null thì giữ giá trị cũ
        if (userDto.getUsername() == null) {
            // giữ nguyên username hiện tại
        }
        if (userDto.getEmail() == null) {
            // giữ nguyên email hiện tại
        }
        // Có thể bổ sung logic thêm nếu cần
    }
}
