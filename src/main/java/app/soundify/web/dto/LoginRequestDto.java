package app.courseproject.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class LoginRequestDto {
    @NotBlank
    @Size(min = 6, max = 20, message = "The username must be between 6 and 20 symbols.")
    String username;

    @NotBlank
    @Size(min = 6, max = 6, message = "The password must be exactly 6 symbols.")
    String password;
}
