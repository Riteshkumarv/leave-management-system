package com.Employee_Leave_Management_System.mapper;

import com.Employee_Leave_Management_System.dto.requestDto.UserRequestDTO;
import com.Employee_Leave_Management_System.dto.responseDto.UserResponseDTO;
import com.Employee_Leave_Management_System.entity.Role;
import com.Employee_Leave_Management_System.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    @Autowired
    PasswordEncoder passwordEncoder;

    // Convert Request DTO -> Entity
    public User toEntity(UserRequestDTO dto, Role role) {
        return User.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword())) // usually encode before saving
                .role(role) // role is fetched from DB by roleId
                .build();
    }

    // Convert Entity -> Response DTO
    public UserResponseDTO toResponse(User user) {
        return UserResponseDTO.builder()
                .id(user.getId())
                .username(user.getUsername())
                .roleName(user.getRole().getRoleName().toString())
                .build();
    }
}

