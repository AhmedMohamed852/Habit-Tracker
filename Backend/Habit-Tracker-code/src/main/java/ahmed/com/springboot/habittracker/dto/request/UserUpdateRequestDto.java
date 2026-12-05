package ahmed.com.springboot.habittracker.dto.request;

import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserUpdateRequestDto {

    @NotNull(message = "your.id.must.not.null")
    private Long id;

    @NotBlank(message = "your.name.must.not.be.blank")
    private String fullName;

    @NotBlank(message = "your.userName.must.not.be.blank")
    private String userName;

    private String profilePicture;

    private String country;
}
