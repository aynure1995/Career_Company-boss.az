package org.example.career_company.service.abstrac;


import org.example.career_company.dto.request.AdminRequestDto;
import org.example.career_company.dto.response.AdminResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface AdminService {
    AdminResponseDto createAdmin(AdminRequestDto dto);
    List<AdminResponseDto> getAllAdmins();
    AdminResponseDto getAdminById(Long id);
    AdminResponseDto updateAdmin(Long id, AdminRequestDto dto);
    void deleteAdmin(Long id);
}