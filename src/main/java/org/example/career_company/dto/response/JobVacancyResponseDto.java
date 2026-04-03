package org.example.career_company.dto.response;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobVacancyResponseDto {

    private Long id;
    private String title;
    private String description;
    private String requirements;
    private String location;
    private Double salary;

    private String companyName;
}
