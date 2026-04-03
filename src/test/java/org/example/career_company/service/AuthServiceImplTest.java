package org.example.career_company.service;



import org.example.career_company.dto.request.LoginRequestDto;
import org.example.career_company.dto.request.RegisterRequestDto;
import org.example.career_company.dto.response.AuthResponseDto;
import org.example.career_company.entity.User;
import org.example.career_company.enums.Role;
import org.example.career_company.repository.UserRepository;
import org.example.career_company.service.concrete.AuthServiceImpl;
import org.example.career_company.util.JwtUtil;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceImplTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private JwtUtil jwtUtil;
    @Mock
    private AuthenticationManager authenticationManager;

    @InjectMocks
    private AuthServiceImpl authService;

    private User user;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setUsername("testuser");
        user.setEmail("test@mail.com");
        user.setPassword("encodedPassword");
        user.setRole(Role.USER);
    }

    @Test
    @DisplayName("Should register user successfully")
    void register_Success() {
        // Given
        RegisterRequestDto dto = new RegisterRequestDto();
        dto.setUsername("testuser");
        dto.setEmail("test@mail.com");
        dto.setPassword("password123");

        when(passwordEncoder.encode(anyString())).thenReturn("encodedPassword");
        when(jwtUtil.generateToken(anyString(), anyString())).thenReturn("mock-token");

        // Act
        AuthResponseDto response = authService.register(dto);

        // Assert
        assertNotNull(response);
        assertEquals("mock-token", response.getToken());
        assertEquals("Uğurla qeydiyyatdan keçdiniz", response.getMessage());
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    @DisplayName("Should throw exception when register DTO is null")
    void register_NullDto_ThrowsException() {
        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> authService.register(null));

        assertTrue(exception.getMessage().contains("DTO məlumatları boşdur"));
    }

    @Test
    @DisplayName("Should login successfully")
    void login_Success() {
        // Given
        LoginRequestDto loginDto = new LoginRequestDto();
        loginDto.setUsername("testuser");
        loginDto.setPassword("password123");

        Authentication auth = mock(Authentication.class);
        when(userRepository.findByUsername("testuser")).thenReturn(Optional.of(user));
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class))).thenReturn(auth);
        when(auth.isAuthenticated()).thenReturn(true);
        when(jwtUtil.generateToken(anyString(), anyString())).thenReturn("mock-token");

        // Act
        AuthResponseDto response = authService.login(loginDto);

        // Assert
        assertNotNull(response);
        assertEquals("mock-token", response.getToken());
        assertTrue(response.getMessage().contains("Success"));
    }

    @Test
    @DisplayName("Should throw exception when user not found during login")
    void login_UserNotFound_ThrowsException() {
        // Given
        LoginRequestDto loginDto = new LoginRequestDto();
        loginDto.setUsername("wronguser");
        when(userRepository.findByUsername("wronguser")).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(Exception.class, () -> authService.login(loginDto));
    }
}
