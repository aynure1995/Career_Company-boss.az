package org.example.career_company.mapper;


import org.example.career_company.dto.response.ApplicationResponseDto;
import org.example.career_company.entity.Application;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class ApplicationMapper {

    public static ApplicationResponseDto toResponse(Application application) {
        if (application == null) {
            return null;
        }

        return ApplicationResponseDto.builder()
                .id(application.getId())

                .username(application.getUser() != null ? application.getUser().getUsername() : "N/A")
                .jobTitle(application.getVacancy() != null ? application.getVacancy().getTitle() : "N/A")
                .companyName(application.getVacancy() != null && application.getVacancy().getCompany() != null
                        ? application.getVacancy().getCompany().getName() : "N/A")
                .status(application.getStatus().name())
                .appliedAt(application.getAppliedAt())
                .build();
    }

    public static List<ApplicationResponseDto> toResponseList(List<Application> applications) {
        return applications.stream()
                .map(ApplicationMapper::toResponse)
                .collect(Collectors.toList());
    }
}
