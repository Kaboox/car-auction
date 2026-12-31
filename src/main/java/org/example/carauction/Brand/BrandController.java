package org.example.carauction.Brand;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.carauction.Brand.Model.BrandDto;
import org.example.carauction.Brand.Model.BrandSummaryDto;
import org.example.carauction.Brand.Model.CreateBrandCommand;
import org.example.carauction.Brand.Model.UpdateBrandCommand;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/brands")
public class BrandController {

    private final BrandService brandService;

    @GetMapping
    public ResponseEntity<List<BrandSummaryDto>> getBrands() {
        return new ResponseEntity<>(brandService.getAll(), HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BrandDto> getBrand(@PathVariable long id) {
        return new ResponseEntity<>(brandService.getBrand(id), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<BrandSummaryDto> create(@RequestBody @Valid CreateBrandCommand createBrandCommand) {
       return new ResponseEntity<>(brandService.create(createBrandCommand), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BrandSummaryDto> update(@PathVariable long id, @RequestBody @Valid UpdateBrandCommand updateBrandCommand) {
        return new ResponseEntity<>(brandService.update(id, updateBrandCommand), HttpStatus.OK);
    }
}
