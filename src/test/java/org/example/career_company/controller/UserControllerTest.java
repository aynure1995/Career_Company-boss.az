package org.example.career_company.controller;


import org.example.career_company.dto.request.UserRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.UserResponseDto;
import org.example.career_company.service.abstrac.UserService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @InjectMocks
    private UserController userController;

    @Test
    @DisplayName("Should create user successfully")
    void createUser_Success() {
        // Given
        UserRequestDto requestDto = new UserRequestDto();
        requestDto.setEmail("test@example.com");

        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setEmail("test@example.com");

        when(userService.createUser(any(UserRequestDto.class))).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<UserResponseDto>> response = userController.createUser(requestDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("User successfully created", response.getBody().getMessage());
        assertEquals("test@example.com", response.getBody().getData().getEmail());
        verify(userService, times(1)).createUser(any());
    }

    @Test
    @DisplayName("Should get all users successfully")
    void getAllUsers_Success() {
        // Given
        UserResponseDto user = new UserResponseDto();
        when(userService.getAllUsers()).thenReturn(List.of(user));

        // Act
        ResponseEntity<BaseResponseDto<List<UserResponseDto>>> response = userController.getAllUsers();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("All users fetched successfully", response.getBody().getMessage());
        assertFalse(response.getBody().getData().isEmpty());
    }

    @Test
    @DisplayName("Should get user by ID successfully")
    void getUserById_Success() {
        // Given
        Long userId = 1L;
        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setId(userId);

        when(userService.getUserById(userId)).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<UserResponseDto>> response = userController.getUserById(userId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(userId, response.getBody().getData().getId());
        assertEquals("User found", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should update user successfully")
    void updateUser_Success() {
        // Given
        Long userId = 1L;
        UserRequestDto updateDto = new UserRequestDto();
        updateDto.setEmail("updated@example.com");

        UserResponseDto responseDto = new UserResponseDto();
        responseDto.setEmail("updated@example.com");

        when(userService.updateUser(eq(userId), any())).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<UserResponseDto>> response = userController.updateUser(userId, updateDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("updated@example.com", response.getBody().getData().getEmail());
        assertEquals("User successfully updated", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should delete user successfully")
    void deleteUser_Success() {
        // Given
        Long userId = 1L;
        doNothing().when(userService).deleteUser(userId);

        // Act
        ResponseEntity<BaseResponseDto<Void>> response = userController.deleteUser(userId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("User successfully deleted", response.getBody().getMessage());
        verify(userService, times(1)).deleteUser(userId);
    }

    @Test
    @DisplayName("Should throw exception when user ID not found")
    void getUserById_NotFound_Exception() {
        // Given
        Long id = 99L;
        when(userService.getUserById(id)).thenThrow(new RuntimeException("User not found"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> userController.getUserById(id));
    }
}
