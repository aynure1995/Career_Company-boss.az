package org.example.career_company.controller;



import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.example.career_company.dto.request.LoginRequestDto;
import org.example.career_company.dto.request.RegisterRequestDto;
import org.example.career_company.dto.response.AuthResponseDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.service.abstrac.AuthService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
@Tag(name = "Authentication", description = "User authentication and registration")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<BaseResponseDto<AuthResponseDto>> register(@Valid @RequestBody RegisterRequestDto dto) {
        AuthResponseDto result = authService.register(dto);

        BaseResponseDto<AuthResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("User successfully registered");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @PostMapping("/login")
    public ResponseEntity<BaseResponseDto<AuthResponseDto>> login(@Valid @RequestBody LoginRequestDto dto) {
        AuthResponseDto result = authService.login(dto);

        BaseResponseDto<AuthResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Login successful");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
}
