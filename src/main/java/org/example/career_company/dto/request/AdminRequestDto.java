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
public class AdminRequestDto {
    @NotBlank(message = "Admin name cannot be empty!")
    private String username;

    @Email(message = "Email must be in a valid format!")
    private String email;

    @NotBlank(message = "Password cannot be empty!")
    private String password;

    private Boolean canManageUsers = true;
    private Boolean canManageCompanies = true;
    private Boolean canManageVacancies = true;
    private Boolean canModerateQuestions = true;

}
