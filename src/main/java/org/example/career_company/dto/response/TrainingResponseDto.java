package org.example.career_company.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TrainingResponseDto {

    private Long id;
    private String title;
    private String description;
    private String provider;
    private Integer duration;
    private String level;
    private String relatedSkills;


}
