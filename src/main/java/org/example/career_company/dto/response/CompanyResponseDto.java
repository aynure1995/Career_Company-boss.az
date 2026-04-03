package org.example.career_company.dto.response;

import lombok.*;

import java.util.List;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyResponseDto {

    private Long id;
    private String name;
    private String description;
    private String location;
    private String email;

    private List<String> vacancies;

}