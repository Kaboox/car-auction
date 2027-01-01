package org.example.carauction.CarModel;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.carauction.CarModel.Model.CarModelDto;
import org.example.carauction.CarModel.Model.CreateCarModelCommand;
import org.example.carauction.CarModel.Model.UpdateCarModelCommand;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/v1/car-models")
public class CarModelController {

    private final CarModelService carModelService;

    @GetMapping
    public List<CarModelDto> getCarModels() {
        return carModelService.getCarModels();
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarModelDto> getCarModel(@PathVariable Long id) {
        return new ResponseEntity<>(carModelService.getCarModel(id), HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<CarModelDto> create(@RequestBody @Valid CreateCarModelCommand command) {
        return new ResponseEntity<>(carModelService.create(command), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarModelDto> update(@PathVariable Long id, @RequestBody @Valid UpdateCarModelCommand updateCarModelCommand) {
        return new ResponseEntity<>(carModelService.update(id, updateCarModelCommand), HttpStatus.OK);
    }

}
