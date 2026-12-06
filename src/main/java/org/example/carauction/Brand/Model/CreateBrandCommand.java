package org.example.carauction.Brand.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.Set;

public record CreateBrandCommand(
        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        String name,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        String countryOfOrigin
) {
    public Brand toEntity() {
        return Brand.builder()
                .name(name.trim())
                .countryOfOrigin(countryOfOrigin.trim())
                .carModels(Set.of())
                .build();
    }
}
