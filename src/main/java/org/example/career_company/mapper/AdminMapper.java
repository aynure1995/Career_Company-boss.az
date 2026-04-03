package org.example.career_company.mapper;


import org.example.career_company.dto.request.AdminRequestDto;
import org.example.career_company.dto.response.AdminResponseDto;
import org.example.career_company.entity.Admin;
import org.springframework.stereotype.Component;

@Component
public class AdminMapper {

    public static AdminResponseDto toResponseDto(Admin admin) {
        if (admin == null) return null;

        AdminResponseDto adminResponseDto = new AdminResponseDto();
        adminResponseDto.setId(admin.getId());
        adminResponseDto.setUsername(admin.getUsername());
        adminResponseDto.setEmail(admin.getEmail());
        adminResponseDto.setCanManageUsers(admin.getCanManageUsers());
        adminResponseDto.setCanManageCompanies(admin.getCanManageCompanies());
        adminResponseDto.setCanManageVacancies(admin.getCanManageVacancies());
        adminResponseDto.setCanModerateQuestions(admin.getCanModerateQuestions());
        return adminResponseDto;
    }

    public static Admin toAdmin(AdminRequestDto adminRequestDto) {
        if (adminRequestDto == null) return null;

        Admin admin = new Admin();
        admin.setUsername(adminRequestDto.getUsername());
        admin.setEmail(adminRequestDto.getEmail());


        admin.setPassword(adminRequestDto.getPassword());

        admin.setCanManageUsers(adminRequestDto.getCanManageUsers());
        admin.setCanManageCompanies(adminRequestDto.getCanManageCompanies());
        admin.setCanManageVacancies(adminRequestDto.getCanManageVacancies());
        admin.setCanModerateQuestions(adminRequestDto.getCanModerateQuestions());
        return admin;
    }
}