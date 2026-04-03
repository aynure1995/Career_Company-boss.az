package org.example.career_company.service.abstrac;


import org.example.career_company.dto.request.CompanyRequestDto;
import org.example.career_company.dto.response.CompanyResponseDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface CompanyService {
    CompanyResponseDto createCompany(CompanyRequestDto dto);
    List<CompanyResponseDto> getAllCompanies();
    CompanyResponseDto getCompanyById(Long id);
    CompanyResponseDto updateCompany(Long id, CompanyRequestDto dto);
    void deleteCompany(Long id);

    Page<CompanyResponseDto> getAllCompanies(Pageable pageable);

    List<JobVacancyResponseDto> getVacanciesByCompany(Long companyId);
}