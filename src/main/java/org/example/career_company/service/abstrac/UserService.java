package org.example.career_company.service.abstrac;


import org.example.career_company.dto.request.UserRequestDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.example.career_company.dto.response.UserResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface UserService {
    UserResponseDto createUser(UserRequestDto dto);
    List<UserResponseDto> getAllUsers();
    UserResponseDto getUserById(Long id);
    UserResponseDto updateUser(Long id, UserRequestDto dto);
    void deleteUser(Long id);

    List<TrainingResponseDto> getUserTrainings(Long userId);
}