package ie.atu.semester2_project;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class traintype {
    @NotBlank
    private String traintypeCode;

    @NotBlank
    @Size(max=100, message="Name cannot be greater than 100 characters")
    private String name;

    @NotBlank
    @Size(max=25, message="Haulage mode cannot be greater than 100 characters")
    private String haulageMode;

    @NotBlank
    @Size(max=25, message="Power mode cannot be greater than 100 characters")
    private String powerMode;

    // One should include the haulage mode (locomotive or multiple unit) as well as power mode (steam, diesel,electric, or battery powered)
}
