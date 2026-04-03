package org.example.career_company.mapper;

import org.example.career_company.dto.request.UserRequestDto;
import org.example.career_company.dto.response.UserResponseDto;
import org.example.career_company.entity.User;
import org.example.career_company.enums.Role;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public static UserResponseDto toResponse(User user) {
        if (user == null) return null;

        UserResponseDto dto = new UserResponseDto();
        dto.setId(user.getId());
        dto.setUsername(user.getUsername());
        dto.setEmail(user.getEmail());

        if (user.getRole() != null) {
            dto.setRole(user.getRole().name());
        }
        if (user.getProfile() != null) {
            dto.setCity(user.getProfile().getCity());
            dto.setCountry(user.getProfile().getCountry());
            dto.setEducation(user.getProfile().getEducation());
        }

        return dto;
    }

    public static User toEntity(UserRequestDto dto) {
        if (dto == null) return null;

        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());

        if (dto.getRole() != null && !dto.getRole().isBlank()) {
            try {
                user.setRole(Role.valueOf(dto.getRole().toUpperCase().trim()));
            } catch (IllegalArgumentException e) {
                user.setRole(Role.USER);
            }
        } else {
            user.setRole(Role.USER);
        }

        return user;
    }
}
