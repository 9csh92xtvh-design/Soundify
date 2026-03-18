package app.courseproject.web.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.hibernate.validator.constraints.URL;

@Builder
@Data
@AllArgsConstructor
@NotBlank
public class EditProfileDto {

    @NotBlank
    @Size(min = 1, max = 50, message = "Invalid first name")
    private String firstName;

    @NotBlank
    @Size(min = 1, max = 50, message = "Invalid last name")
    private String lastName;

    @NotBlank
    @Email(message = "Invalid email format")
    private String email;

    @URL(message = "Invalid URL")
    private String profilePictureUrl;
}
