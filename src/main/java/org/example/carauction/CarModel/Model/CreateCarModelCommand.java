package org.example.carauction.CarModel.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import org.example.carauction.common.Segment;

@Builder
public record CreateCarModelCommand(
        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        String name,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        Segment segment,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        @Positive(message = "VALUE_NOT_POSITIVE")
        Long brandId
) {
    public CarModel toEntity() {
        return CarModel.builder()
                .name(name.trim())
                .segment(segment)
                .build();
    }
}
