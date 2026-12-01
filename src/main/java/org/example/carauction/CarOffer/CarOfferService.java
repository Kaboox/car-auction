package org.example.carauction.CarOffer;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.carauction.CarModel.CarModelRepository;
import org.example.carauction.CarModel.Model.CarModel;
import org.example.carauction.CarOffer.Model.CarOffer;
import org.example.carauction.CarOffer.Model.CarOfferDto;
import org.example.carauction.CarOffer.Model.CreateCarOfferCommand;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarOfferService {

    private final CarOfferRepository carOfferRepository;
    private final CarModelRepository carModelRepository;

    public List<CarOfferDto> getAll() {
        return carOfferRepository.findAll()
                .stream()
                .map(CarOfferDto::fromEntity)
                .toList();
    }

    public CarOfferDto create(CreateCarOfferCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("Create Car offer command cannot be null");
        }
        validateCommand(command);

        CarModel carModel = carModelRepository.findById(command.carModelId())
                .orElseThrow(() -> new EntityNotFoundException("Car model with provided id " + command.carModelId() + " not found"));


        CarOffer carOfferToSave = carOfferRepository.save(command.toEntity());
        carOfferToSave.setCarModel(carModel);


        return CarOfferDto.fromEntity(carOfferToSave);

    }

    private void validateCommand(CreateCarOfferCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("Create car offer command cannot be null");
        }
        if (command.title() == null || command.title().isBlank()) {
            throw new IllegalArgumentException("Car offer title cannot be null or empty");
        }
        if (command.vin() == null || command.vin().trim().length() != 17) {
            throw new IllegalArgumentException("Vin number cannot be null or invalid (not 17) length");
        }
        if (command.productionYear() == null || command.productionYear() < 1900 || command.productionYear() > Year.now().getValue()) {
            throw new IllegalArgumentException("Production year cannot be null, less than 1900 or greater than current year");
        }
        if (command.mileage() == null || command.mileage() < 0) {
            throw new IllegalArgumentException("Mileage cannot be null or negative");
        }
        if (command.price() == null || command.price().compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException("Price cannot be null or less than or equal to 0");
        }
        if (command.accidentFree() == null) {
            throw new IllegalArgumentException("Accident free cannot be null");
        }
        if (command.carModelId() == null || command.carModelId() <= 0) {
            throw new IllegalArgumentException("Car Model ID cannot be null or less than or equal to 0");
        }
        if (command.engine() == null) {
            throw new IllegalArgumentException("Engine cannot be null");
        }
        if (command.engine().getFuelType() == null ) {
            throw new IllegalArgumentException("Engine fuel type cannot be null");
        }
        if (command.engine().getTransmission() == null) {
            throw new IllegalArgumentException("Engine transmission cannot be null or empty");
        }
        if (command.engine().getHorsePower() == null || command.engine().getHorsePower() <= 0) {
            throw new IllegalArgumentException("Engine horsepower cannot be null or less than or equal to 0");
        }
        if (command.engine().getCapacity() == null || command.engine().getCapacity() <= 0) {
            throw new IllegalArgumentException("Engine capacity cannot be null or less than or equal to 0");
        }
    }
}
