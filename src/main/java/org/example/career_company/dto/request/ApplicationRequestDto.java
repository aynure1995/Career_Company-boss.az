package org.example.career_company.dto.request;


import lombok.*;

@Getter
@Setter
@ToString
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationRequestDto {
    private Long userId;
    private Long vacancyId;
}
