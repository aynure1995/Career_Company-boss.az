package org.example.career_company.mapper;


import org.example.career_company.dto.request.CompanyRequestDto;
import org.example.career_company.dto.response.CompanyResponseDto;
import org.example.career_company.entity.Company;
import org.example.career_company.entity.JobVacancy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CompanyMapper {

    public static CompanyResponseDto toResponse(Company company) {
        CompanyResponseDto companyResponseDto = new CompanyResponseDto();
        companyResponseDto.setId(company.getId());
        companyResponseDto.setName(company.getName());
        companyResponseDto.setDescription(company.getDescription());
        companyResponseDto.setEmail(company.getEmail());
        companyResponseDto.setLocation(company.getLocation());
        List<String> vacancyTitles = company.getVacancies()
                .stream()
                .map(JobVacancy::getTitle)
                .toList();
        companyResponseDto.setVacancies(vacancyTitles);

        return companyResponseDto;
    }

    public static Company toEntity(CompanyRequestDto dto) {
        Company company = new Company();
        company.setName(dto.getName());
        company.setDescription(dto.getDescription());
        company.setLocation(dto.getLocation());
        company.setEmail(dto.getEmail());
        return company;

    }
}
