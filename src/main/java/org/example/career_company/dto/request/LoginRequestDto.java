package org.example.career_company.dto.request;


import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LoginRequestDto {
    @Schema(description = "Username of the user", example = "Aynura")
    private String username;

    @Schema(description = "Password of the user", example = "277776767")
    private String password;
}
