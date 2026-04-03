package org.example.career_company.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AdminResponseDto {

    private Long id;
    private String username;
    private String email;

    private Boolean canManageUsers;
    private Boolean canManageCompanies;
    private Boolean canManageVacancies;
    private Boolean canModerateQuestions;

}