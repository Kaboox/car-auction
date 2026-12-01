package org.example.carauction.CarOffer.Model;

import lombok.Builder;
import org.example.carauction.Engine.Model.Engine;
import org.example.carauction.common.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Builder
public record CarOfferDto(
        Long id,
        String title,
        String vin,
        Integer productionYear,
        Integer mileage,
        BigDecimal price,
        Engine engine,
        Boolean accidentFree,
        Status status,
        LocalDateTime createdAt,
        Long carModelId,
        String carModelName,
        String brandName
) {
    public static CarOfferDto fromEntity(CarOffer carOffer) {
        return CarOfferDto.builder()
                .id(carOffer.getId())
                .title(carOffer.getTitle())
                .vin(carOffer.getVin())
                .productionYear(carOffer.getProductionYear())
                .mileage(carOffer.getMileage())
                .price(carOffer.getPrice())
                .engine(carOffer.getEngine())
                .accidentFree(carOffer.getAccidentFree())
                .status(carOffer.getStatus())
                .createdAt(carOffer.getCreatedAt())
                .carModelId(carOffer.getCarModel().getId())
                .carModelName(carOffer.getCarModel().getName())
                .brandName(carOffer.getCarModel().getBrand().getName())
                .build();
    }
}
