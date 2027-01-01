package org.example.carauction.CarModel;

import lombok.RequiredArgsConstructor;
import org.example.carauction.Brand.BrandRepository;
import org.example.carauction.Brand.Model.Brand;
import org.example.carauction.CarModel.Model.CarModel;
import org.example.carauction.CarModel.Model.CarModelDto;
import org.example.carauction.CarModel.Model.CreateCarModelCommand;
import org.example.carauction.CarModel.Model.UpdateCarModelCommand;
import org.example.carauction.common.exception.AuctionException;
import org.example.carauction.common.exception.ResourceAlreadyExistsException;
import org.example.carauction.common.exception.ResourceNotFoundException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarModelService {

    private final CarModelRepository carModelRepository;
    private final BrandRepository brandRepository;

    @Transactional(readOnly = true)
    public List<CarModelDto> getCarModels() {
        return carModelRepository.findAll()
                .stream().map(CarModelDto::fromEntity)
                .toList();
    }

    @Transactional(readOnly = true)
    public CarModelDto getCarModel(Long id) {
        return carModelRepository.findById(id)
                .map(CarModelDto::fromEntity)
                .orElseThrow(() -> new AuctionException("Car model with id: " + id + " not found"));
    }

    @Transactional
    public CarModelDto create(CreateCarModelCommand command) {
        if (command == null) {
            throw new IllegalArgumentException("Car model cannot be null");
        }

        Brand brand = brandRepository.findById(command.brandId())
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found"));


        CarModel carModel = command.toEntity();
        carModel.setBrand(brand);

        return CarModelDto.fromEntity(carModelRepository.save(carModel));
    }

    @Transactional
    public CarModelDto update(Long id, UpdateCarModelCommand updateCarModelCommand) {
        if (updateCarModelCommand == null) {
            throw new IllegalArgumentException("Car model update command cannot be null");
        }

        CarModel carModel = carModelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car model: " + id + " not found in db"));

        if (!carModel.getVersion().equals(updateCarModelCommand.version())) {
            throw new ObjectOptimisticLockingFailureException(CarModel.class, id);
        }

        carModel.setName(updateCarModelCommand.name().trim());
        carModel.setSegment(updateCarModelCommand.segment());

        return CarModelDto.fromEntity(carModel);
    }
}
