package org.example.career_company.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Entity
@Table(name = "admin")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
public class Admin {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Admin name cannot be empty!")
    @Column(nullable = false, unique = true)
    private String username;

    @Email(message = "Email should be in a valid format!")
    @Column(nullable = false, unique = true)
    private String email;

    @NotBlank(message = "Password cannot be empty!")
    @Column(nullable = false, unique = true)
    private String password;

    private Boolean canManageUsers = true;
    private Boolean canManageCompanies = true;
    private Boolean canManageVacancies = true;
    private Boolean canModerateQuestions = true;

}
