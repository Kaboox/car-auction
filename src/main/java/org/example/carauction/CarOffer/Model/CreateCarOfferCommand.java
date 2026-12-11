package org.example.carauction.CarOffer.Model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import org.example.carauction.Engine.Model.Engine;
import java.math.BigDecimal;

public record CreateCarOfferCommand(
        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        String title,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        String vin,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        @Positive(message = "VALUE_NOT_POSITIVE")
        Integer productionYear,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        @Positive(message = "VALUE_NOT_POSITIVE")
        Integer mileage,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        @Positive(message = "VALUE_NOT_POSITIVE")
        BigDecimal price,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        Engine engine,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        Boolean accidentFree,

        @NotNull(message = "NULL_VALUE")
        @NotBlank(message = "BLANK_VALUE")
        Long carModelId

) {
    public CarOffer toEntity() {
        return CarOffer.builder()
                .title(title)
                .vin(vin)
                .productionYear(productionYear)
                .mileage(mileage)
                .price(price)
                .engine(engine)
                .accidentFree(accidentFree)
                .build();
    }
}
