package org.example.career_company.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthResponseDto {
    @Schema(description = "JWT token for authenticated user", example = "mySecretKeyForJWTGeneration123456789")
    private String token;

    @Schema(description = "Response message", example = "Login successful")
    private String message;
}
