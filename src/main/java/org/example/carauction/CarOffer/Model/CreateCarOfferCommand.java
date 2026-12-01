package org.example.carauction.CarOffer.Model;

import org.example.carauction.Engine.Model.Engine;
import java.math.BigDecimal;

public record CreateCarOfferCommand(
        String title,
        String vin,
        Integer productionYear,
        Integer mileage,
        BigDecimal price,
        Engine engine,
        Boolean accidentFree,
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
