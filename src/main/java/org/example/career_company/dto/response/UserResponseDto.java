package org.example.career_company.dto.response;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserResponseDto {

    private Long id;
    private String username;
    private String email;
    private String role;

    private String city;
    private String country;
    private String education;

    public UserResponseDto(String username, String email) {
        this.username = username;
        this.email = email;
    }
}

