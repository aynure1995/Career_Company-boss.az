package org.example.career_company.service;



import org.example.career_company.dto.request.UserRequestDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.example.career_company.dto.response.UserResponseDto;
import org.example.career_company.entity.Training;
import org.example.career_company.entity.User;
import org.example.career_company.enums.Role;
import org.example.career_company.repository.UserRepository;
import org.example.career_company.service.concrete.UserServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceImplTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserServiceImpl userService;

    private User user;
    private UserRequestDto requestDto;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setUsername("johndoe");
        user.setEmail("john@example.com");
        user.setPassword("encoded_pass");
        user.setRole(Role.USER);
        user.setTrainings(new ArrayList<>());

        requestDto = new UserRequestDto();
        requestDto.setUsername("johndoe");
        requestDto.setPassword("plain_pass");
        requestDto.setEmail("john@example.com");
        requestDto.setRole("USER");
    }

    @Test
    @DisplayName("Should create user with encoded password")
    void createUser_Success() {
        // Given
        when(passwordEncoder.encode(anyString())).thenReturn("encoded_pass");
        when(userRepository.save(any(User.class))).thenReturn(user);

        // Act
        UserResponseDto result = userService.createUser(requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("johndoe", result.getUsername());
        verify(passwordEncoder, times(1)).encode("plain_pass");
        verify(userRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should update user and change role successfully")
    void updateUser_Success() {
        // Given
        requestDto.setRole("ADMIN");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(userRepository.save(any(User.class))).thenReturn(user);

        // Act
        UserResponseDto result = userService.updateUser(1L, requestDto);

        // Assert
        assertNotNull(result);
        verify(userRepository).save(argThat(u -> u.getRole() == Role.ADMIN));
    }

    @Test
    @DisplayName("Should throw exception for invalid role during update")
    void updateUser_InvalidRole_ThrowsException() {
        // Given
        requestDto.setRole("SUPER_POWER");
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> userService.updateUser(1L, requestDto));

        assertTrue(exception.getMessage().contains("does not exist"));
    }

    @Test
    @DisplayName("Should get user by ID or throw exception")
    void getUserById_Success_And_NotFound() {
        // Success case
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        assertNotNull(userService.getUserById(1L));

        // Not Found case
        when(userRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(RuntimeException.class, () -> userService.getUserById(99L));
    }

    @Test
    @DisplayName("Should return user's training list")
    void getUserTrainings_Success() {
        // Given
        Training training = new Training();
        training.setTitle("Spring Test");
        user.getTrainings().add(training);

        when(userRepository.findById(1L)).thenReturn(Optional.of(user));

        // Act
        List<TrainingResponseDto> result = userService.getUserTrainings(1L);

        // Assert
        assertEquals(1, result.size());
        assertEquals("Spring Test", result.get(0).getTitle());
    }

    @Test
    @DisplayName("Should delete user by ID")
    void deleteUser_Success() {
        // Act
        userService.deleteUser(1L);

        // Assert
        verify(userRepository, times(1)).deleteById(1L);
    }
}
