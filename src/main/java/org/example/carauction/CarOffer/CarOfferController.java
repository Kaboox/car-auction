package org.example.carauction.CarOffer;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.carauction.CarOffer.Model.CarOfferDto;
import org.example.carauction.CarOffer.Model.CreateCarOfferCommand;
import org.example.carauction.CarOffer.Model.UpdateCarOfferCommand;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/offers")
public class CarOfferController {

    private final CarOfferService carOfferService;

    @GetMapping
    public ResponseEntity<PagedModel<CarOfferDto>> getAll(@PageableDefault(sort = "id", direction = Sort.Direction.ASC) Pageable pageable) {
        Page<CarOfferDto> carOfferDtoPage = carOfferService.getAll(pageable);
        return new ResponseEntity<>(new PagedModel<>(carOfferDtoPage), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CarOfferDto> get(@PathVariable Long id) {
        return new ResponseEntity<>(carOfferService.get(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<CarOfferDto> create(@RequestBody @Valid CreateCarOfferCommand command) {
        return new ResponseEntity<>(carOfferService.create(command), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarOfferDto> update(@PathVariable Long id, @RequestBody @Valid UpdateCarOfferCommand command) {
        return new ResponseEntity<>(carOfferService.update(id, command), HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        carOfferService.delete(id);
        return ResponseEntity.noContent().build();
    }

}
