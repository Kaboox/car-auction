package org.example.carauction.CarOffer.Model;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import org.example.carauction.Engine.Model.Engine;

import java.math.BigDecimal;

public record UpdateCarOfferCommand(

        @NotBlank(message = "Title cannot be blank")
        String title,

        @NotBlank(message = "VIN cannot be blank")
        @Size(min = 17, max = 17, message = "VIN must be exactly 17 characters")
        String vin,

        @NotNull(message = "Production year is required")
        @Min(value = 1900, message = "Production year must be valid")
        Integer productionYear,

        @NotNull(message = "Mileage is required")
        @PositiveOrZero(message = "Mileage cannot be negative")
        Integer mileage,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than zero")
        BigDecimal price,

        @NotNull(message = "Engine details are required")
        Engine engine,

        @NotNull(message = "Accident free status is required")
        Boolean accidentFree,

        @NotNull(message = "Version is required")
        Long version

) {
}