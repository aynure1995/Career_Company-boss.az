package org.example.career_company.dto.response;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProfileResponseDto {
    private Long id;
    private String city;
    private String country;
    private String education;
    private String aboutMe;
    private String skills;

    private String username;
    private String email;

}