package org.example.career_company.controller;


import org.example.career_company.dto.request.LoginRequestDto;
import org.example.career_company.dto.request.RegisterRequestDto;
import org.example.career_company.dto.response.AuthResponseDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.service.abstrac.AuthService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Objects;

// DÜZGÜN ASSERTION VƏ MOCKITO IMPORTLARI
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthService authService;

    @InjectMocks
    private AuthController authController;

    private AuthResponseDto authResponseDto;

    @BeforeEach
    void setUp() {
        authResponseDto = AuthResponseDto.builder()
                .token("mock-jwt-token")
                .message("Operation successful")
                .build();
    }

    @Test
    @DisplayName("Should register user successfully")
    void register_Success() {
        RegisterRequestDto registerDto = new RegisterRequestDto();
        when(authService.register(any())).thenReturn(authResponseDto);

        ResponseEntity<BaseResponseDto<AuthResponseDto>> response = authController.register(registerDto);

        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("mock-jwt-token", response.getBody().getData().getToken());
        verify(authService, times(1)).register(any());
    }

    @Test
    @DisplayName("Should login successfully")
    void login_Success() {
        LoginRequestDto loginDto = new LoginRequestDto();
        when(authService.login(any())).thenReturn(authResponseDto);

        ResponseEntity<BaseResponseDto<AuthResponseDto>> response = authController.login(loginDto);

        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Login successful", response.getBody().getMessage());
        assertEquals("mock-jwt-token", Objects.requireNonNull(response.getBody().getData()).getToken());
        verify(authService, times(1)).login(any());
    }
}
