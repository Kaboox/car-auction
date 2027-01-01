package org.example.carauction.Brand;

import lombok.RequiredArgsConstructor;
import org.example.carauction.Brand.Model.Brand;
import org.example.carauction.Brand.Model.BrandDto;
import org.example.carauction.Brand.Model.BrandSummaryDto;
import org.example.carauction.Brand.Model.CreateBrandCommand;
import org.example.carauction.Brand.Model.UpdateBrandCommand;
import org.example.carauction.CarModel.CarModelRepository;
import org.example.carauction.CarModel.Model.CarModelDto;
import org.example.carauction.common.exception.AuctionException;
import org.example.carauction.common.exception.ResourceAlreadyExistsException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository brandRepository;
    private final CarModelRepository carModelRepository;

    @Transactional(readOnly = true)
    public Page<BrandSummaryDto> getAll(Pageable pageable) {
        return brandRepository.findAllSummary(pageable);
    }

    @Transactional(readOnly = true)
    public BrandDto getBrand(Long id) {
        return brandRepository.findById(id)
                .map(BrandDto::fromEntity)
                .orElseThrow(() -> new AuctionException(""));

//        BrandSummaryDto brandSummaryDto = brandRepository.findSummaryById(id)
//                .orElseThrow(() -> new AuctionException("Brand with id: " + id + " not found"));
//
//        Set<CarModelDto> carModelDtoSet = carModelRepository.findAllDtoByBrandId(id);
//
//        return BrandDto.builder()
//                .id(brandSummaryDto.id())
//                .name(brandSummaryDto.name())
//                .countryOfOrigin(brandSummaryDto.countryOfOrigin())
//                .version(brandSummaryDto.version())
//                .carModels(carModelDtoSet)
//                .build();
    }

    @Transactional(readOnly = true)
    public Page<CarModelDto> getCarModels(Long id, Pageable pageable) {
        return carModelRepository.findAllByBrandId(id, pageable)
                .map(CarModelDto::fromEntity);
    }

    @Transactional
    public BrandSummaryDto create(CreateBrandCommand createBrandCommand) {
        if (createBrandCommand == null) {
            throw new IllegalArgumentException("Cannot pass null brand");
        }
        if (brandRepository.existsByNameIgnoreCase(createBrandCommand.name().trim())) {
            throw new ResourceAlreadyExistsException("Brand: " + createBrandCommand.name() + " already exists in db");
        }

        Brand brandToSave = createBrandCommand.toEntity();

        return BrandSummaryDto.fromEntity(brandRepository.save(brandToSave));
    }

    @Transactional
    public BrandSummaryDto update(long id, UpdateBrandCommand updateBrandCommand) {
        if (updateBrandCommand == null) {
            throw new IllegalArgumentException("Cannot pass null brand");
        }
        if (!brandRepository.existsById(id)) {
            throw new AuctionException("Cannot find brand: " + id + " in db");
        }

        Brand brandToSave = Brand.builder()
                .id(id)
                .name(updateBrandCommand.name())
                .countryOfOrigin(updateBrandCommand.countryOfOrigin())
                .version(updateBrandCommand.version())
                .build();

        return BrandSummaryDto.fromEntity(brandRepository.saveAndFlush(brandToSave));

    }
}
