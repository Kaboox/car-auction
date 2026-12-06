package org.example.carauction.CarOffer;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.carauction.CarOffer.Model.CarOfferDto;
import org.example.carauction.CarOffer.Model.CreateCarOfferCommand;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/offers")
public class CarOfferController {

    private final CarOfferService carOfferService;

    @GetMapping
    public List<CarOfferDto> getAll() {
        return carOfferService.getAll();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarOfferDto create(@RequestBody @Valid CreateCarOfferCommand command) {
        return carOfferService.create(command);

    }

}
