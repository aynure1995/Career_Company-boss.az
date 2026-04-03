package org.example.career_company.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileRequestDto {

    @NotBlank(message = "City cannot be empty!")
    private String city;

    @NotBlank(message = "Country cannot be empty!")
    private String country;

    private String education;

    @Size(max = 2000, message = "About me section is too long")
    private String aboutMe;

    private String skills;

    private Long userId;
}
