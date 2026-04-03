package org.example.career_company.dto.request;


import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobVacancyRequestDto {

    @NotBlank(message = "Vacancy name cannot be empty!")
    private String title;

    private String description;
    private String requirements;
    private String location;
    private Double salary;

    private Long companyId;
}
