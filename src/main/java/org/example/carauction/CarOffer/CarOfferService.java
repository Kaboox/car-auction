package org.example.carauction.CarOffer;

import lombok.RequiredArgsConstructor;
import org.example.carauction.CarModel.CarModelRepository;
import org.example.carauction.CarModel.Model.CarModel;
import org.example.carauction.CarOffer.Model.CarOffer;
import org.example.carauction.CarOffer.Model.CarOfferDto;
import org.example.carauction.CarOffer.Model.CreateCarOfferCommand;
import org.example.carauction.CarOffer.Model.UpdateCarOfferCommand;
import org.example.carauction.common.exception.ResourceAlreadyExistsException;
import org.example.carauction.common.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Year;


@Service
@RequiredArgsConstructor
public class CarOfferService {

    private final CarOfferRepository carOfferRepository;
    private final CarModelRepository carModelRepository;

    @Transactional(readOnly = true)
    public Page<CarOfferDto> getAll(Pageable pageable) {
        return carOfferRepository.findAllAsDto(pageable);
    }

    @Transactional(readOnly = true)
    public CarOfferDto get(Long id) {
        return carOfferRepository.findByIdAsDto(id);
    }

    @Transactional
    public CarOfferDto create(CreateCarOfferCommand command) {
        validateProductionYear(command.productionYear());
        String normalizedVin = command.vin().trim();
        if (carOfferRepository.existsByVinIgnoreCase(normalizedVin)) {
            throw new ResourceAlreadyExistsException("Offer with vin: " + normalizedVin + " already created");
        }
        CarModel carModel = carModelRepository.findById(command.carModelId())
                .orElseThrow(() -> new ResourceNotFoundException("Car model with id " + command.carModelId() + " not found"));

        CarOffer carOfferToSave = command.toEntity();
        carOfferToSave.setCarModel(carModel);

        return CarOfferDto.fromEntity(carOfferRepository.save(carOfferToSave));
    }

    @Transactional
    public CarOfferDto update(Long id, UpdateCarOfferCommand command) {
        CarOffer carOffer = carOfferRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car offer with id: " + id + " not found in db"));

        if (!carOffer.getVersion().equals(command.version())) {
            throw new ObjectOptimisticLockingFailureException(CarOffer.class, id);
        }
        validateProductionYear(command.productionYear());

        carOffer.setTitle(command.title().trim());
        carOffer.setVin(command.vin().trim());
        carOffer.setProductionYear(command.productionYear());
        carOffer.setMileage(command.mileage());
        carOffer.setPrice(command.price());
        carOffer.setEngine(command.engine());
        carOffer.setAccidentFree(command.accidentFree());

        carOfferRepository.flush();
        return CarOfferDto.fromEntity(carOffer);
    }

    @Transactional
    public void delete(Long id) {
        if (!carOfferRepository.existsById(id)) {
            throw new ResourceNotFoundException("Car offer with id: " + id + " not found");
        }
        carOfferRepository.deleteById(id);
    }

    private void validateProductionYear(int productionYear) {
        int maxAllowedYear = Year.now().getValue() + 1;
        if (productionYear > maxAllowedYear) {
            throw new IllegalArgumentException("Production year cannot be greater than " + maxAllowedYear);
        }
    }

}
