package org.example.career_company.service.concrete;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.UserService;
import org.example.career_company.dto.request.UserRequestDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.example.career_company.dto.response.UserResponseDto;
import org.example.career_company.mapper.TrainingMapper;
import org.example.career_company.mapper.UserMapper;
import org.example.career_company.entity.User;
import org.example.career_company.enums.Role;
import org.example.career_company.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    @Transactional
    public UserResponseDto createUser(UserRequestDto dto) {
        log.info("New user creating: {}", dto.getUsername());

        User user = UserMapper.toEntity(dto);
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        User saved = userRepository.save(user);
        return UserMapper.toResponse(saved);
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        log.info("Listing all users");
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        log.info("Finding user by id: {}", id);
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return UserMapper.toResponse(user);
    }

    @Override
    @Transactional
    public UserResponseDto updateUser(Long id, UserRequestDto dto) {
        log.info("Updating user id: {}", id);
        User existing = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        existing.setUsername(dto.getUsername());
        existing.setEmail(dto.getEmail());
        if (dto.getPassword() != null && !dto.getPassword().isBlank()) {
            existing.setPassword(passwordEncoder.encode(dto.getPassword()));
        }

        try {
            existing.setRole(Role.valueOf(dto.getRole().toUpperCase()));
        } catch (IllegalArgumentException e) {
            log.error("Invalid role: {}", dto.getRole());
            throw new RuntimeException("Role '" + dto.getRole() + "' does not exist!");
        }

        User saved = userRepository.save(existing);
        return UserMapper.toResponse(saved);
    }

    @Override
    public void deleteUser(Long id) {
        log.warn("Deleting user id: {}", id);
        userRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TrainingResponseDto> getUserTrainings(Long userId) {
        log.info("Fetching trainings for user: {}", userId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found!"));

        return user.getTrainings().stream()
                .map(TrainingMapper::toResponse)
                .collect(Collectors.toList());
    }
}
