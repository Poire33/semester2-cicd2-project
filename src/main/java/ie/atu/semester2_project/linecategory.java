package ie.atu.semester2_project;

import jakarta.validation.constraints.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class linecategory {
    @NotBlank
    private String linecategoryCode;

    @NotBlank
    @Size(max=100, message="Name cannot be greater than 100 characters")
    private String name;

    @NotBlank
    @Size(max=25, message="Traffic type cannot be greater than 100 characters")
    private String trafficType; // set to intercity, high-speed, commuter, freight, or mixed (heavy rail)

    @NotBlank
    private Boolean reservations; // set to true for mandatory reservations, set to false when reservations are not mandatory or impossible
}
