package com.example.security.security_jwt.domain.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.security.security_jwt.domain.model.Role;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Role findByName(String name);
    boolean existsByName(String name);
}
