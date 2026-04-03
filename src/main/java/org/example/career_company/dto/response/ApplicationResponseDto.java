package org.example.career_company.dto.response;

import lombok.*;

import java.time.LocalDateTime;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationResponseDto {
    private Long id;
    private String username;
    private String jobTitle;
    private String companyName;
    private String status;
    private LocalDateTime appliedAt;
}
