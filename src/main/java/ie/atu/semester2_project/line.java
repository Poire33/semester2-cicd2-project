package ie.atu.semester2_project;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class line {
    @NotBlank
    private String lineCode;

    @NotBlank
    @Size(max=100, message="Name cannot be greater than 100 characters")
    private String name;

    @NotBlank
    @Min(1)
    @Max(4)
    private int trackCount;
}
