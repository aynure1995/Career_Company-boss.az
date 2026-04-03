package org.example.career_company.service.abstrac;


import org.example.career_company.dto.request.LoginRequestDto;
import org.example.career_company.dto.request.RegisterRequestDto;
import org.example.career_company.dto.response.AuthResponseDto;
import org.springframework.stereotype.Service;

@Service
public interface AuthService {
    AuthResponseDto register(RegisterRequestDto dto);
    AuthResponseDto login(LoginRequestDto dto);
}
