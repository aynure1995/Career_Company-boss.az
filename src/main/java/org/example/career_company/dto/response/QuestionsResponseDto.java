package org.example.career_company.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class QuestionsResponseDto {

    private Long id;
    private String content;

    private String username;
    private String email;
}
