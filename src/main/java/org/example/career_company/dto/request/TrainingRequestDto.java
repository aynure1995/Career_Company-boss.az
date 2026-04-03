package org.example.career_company.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TrainingRequestDto {

    @NotBlank(message = "Təlim adı boş ola bilməz!")
    private String title;

    private String description;

    @NotBlank(message = "Təlimi təşkil edən (provider) qeyd edilməlidir")
    private String provider;

    @Min(value = 1, message = "Müddət minimum 1 saat olmalıdır")
    private Integer duration;

    private String level;
    private String relatedSkills;
}
