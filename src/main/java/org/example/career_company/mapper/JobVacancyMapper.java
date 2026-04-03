package org.example.career_company.mapper;


import org.example.career_company.dto.request.JobVacancyRequestDto;
import org.example.career_company.dto.response.JobVacancyResponseDto;
import org.example.career_company.entity.Company;
import org.example.career_company.entity.JobVacancy;
import org.springframework.stereotype.Component;

@Component
public class JobVacancyMapper {
    public static JobVacancyResponseDto toResponse(JobVacancy vacancy) {
        JobVacancyResponseDto jobVacancyResponseDto = new JobVacancyResponseDto();
        jobVacancyResponseDto.setId(vacancy.getId());
        jobVacancyResponseDto.setTitle(vacancy.getTitle());
        jobVacancyResponseDto.setDescription(vacancy.getDescription());
        jobVacancyResponseDto.setRequirements(vacancy.getRequirements());
        jobVacancyResponseDto.setLocation(vacancy.getLocation());
        jobVacancyResponseDto.setSalary(vacancy.getSalary());
        jobVacancyResponseDto.setCompanyName(vacancy.getCompany().getName());
        return jobVacancyResponseDto;
    }

    public static JobVacancy toEntity(JobVacancyRequestDto dto, Company company) {
        JobVacancy vacancy = new JobVacancy();
        vacancy.setTitle(dto.getTitle());
        vacancy.setDescription(dto.getDescription());
        vacancy.setRequirements(dto.getRequirements());
        vacancy.setLocation(dto.getLocation());
        vacancy.setSalary(dto.getSalary());
        vacancy.setCompany(company);
        return vacancy;

    }
}
