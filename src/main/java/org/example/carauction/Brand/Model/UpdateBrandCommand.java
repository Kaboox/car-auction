package org.example.carauction.Brand.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateBrandCommand(

    @NotBlank(message = "BLANK_VALUE")
    String name,

    @NotBlank(message = "BLANK_VALUE")
    String countryOfOrigin,

    @NotNull(message = "NULL_VALUE")
    Long version
) {
}
