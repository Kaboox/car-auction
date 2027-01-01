package org.example.carauction.CarModel.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.carauction.common.Segment;

public record UpdateCarModelCommand(

        @NotBlank(message = "BLANK_VALUE")
        String name,

        @NotNull(message = "NULL_VALUE")
        Segment segment,

        @NotNull(message = "NULL_VALUE")
        Long version
) {
}
