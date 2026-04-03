package org.example.career_company.dto.request;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyRequestDto {

    @NotBlank(message = "Company name cannot be empty!")
    private String name;

    private String description;
    private String location;

    @Email(message = "Email must be in a valid format")
    private String email;


}