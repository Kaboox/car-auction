package org.example.carauction.CarOffer;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.example.carauction.CarModel.CarModelRepository;
import org.example.carauction.CarModel.Model.CarModel;
import org.example.carauction.CarOffer.Model.CarOffer;
import org.example.carauction.CarOffer.Model.CarOfferDto;
import org.example.carauction.CarOffer.Model.CreateCarOfferCommand;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Year;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CarOfferService {

    private final CarOfferRepository carOfferRepository;
    private final CarModelRepository carModelRepository;

    @Transactional(readOnly = true)
    public List<CarOfferDto> getAll() {
        return carOfferRepository.findAll()
                .stream()
                .map(CarOfferDto::fromEntity)
                .toList();
    }

    @Transactional
    public CarOfferDto create(CreateCarOfferCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("Create Car offer command cannot be null");
        }

        CarModel carModel = carModelRepository.findById(command.carModelId())
                .orElseThrow(() -> new EntityNotFoundException("Car model with provided id " + command.carModelId() + " not found"));


        CarOffer carOfferToSave = carOfferRepository.save(command.toEntity());
        carOfferToSave.setCarModel(carModel);


        return CarOfferDto.fromEntity(carOfferToSave);

    }

}
