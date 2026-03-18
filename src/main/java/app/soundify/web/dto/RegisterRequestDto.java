package app.courseproject.web.dto;

import jakarta.validation.constraints.Email;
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
public class RegisterRequestDto {

    @NotBlank
    @Size(min = 6, max = 20, message = "The username must be between 6 and 20 symbols.")
    String username;

    @NotBlank
    @Email(message = "Invalid email format.")
    String email;

    @NotBlank
    @Size(min = 8, max = 20, message = "The password must be between 8 and 20 symbols.")
    String password;

    @NotBlank
    @Size(min = 8, max = 20, message = "The confirm password must be between 8 and 20 symbols.")
    String confirmPassword;
}