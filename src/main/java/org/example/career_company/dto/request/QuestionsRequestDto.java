package org.example.career_company.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class QuestionsRequestDto {
    @NotBlank(message = "Question text cannot be empty!")
    private String content;

    private Long userId;
}
