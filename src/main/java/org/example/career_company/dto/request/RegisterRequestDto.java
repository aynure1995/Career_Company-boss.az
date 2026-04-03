package org.example.career_company.dto.request;


import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RegisterRequestDto {
    @JsonProperty("username")
    private String username;

    @JsonProperty("email")
   private String email;

    @JsonProperty("password")
    private String password;


}
