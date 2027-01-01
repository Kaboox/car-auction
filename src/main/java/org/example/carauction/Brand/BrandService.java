package org.example.carauction.Brand;

import lombok.RequiredArgsConstructor;
import org.example.carauction.Brand.Model.Brand;
import org.example.carauction.Brand.Model.BrandDto;
import org.example.carauction.Brand.Model.BrandSummaryDto;
import org.example.carauction.Brand.Model.CreateBrandCommand;
import org.example.carauction.Brand.Model.UpdateBrandCommand;
import org.example.carauction.CarModel.CarModelRepository;
import org.example.carauction.CarModel.Model.CarModelDto;
import org.example.carauction.common.exception.ResourceAlreadyExistsException;
import org.example.carauction.common.exception.ResourceNotFoundException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;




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
                .orElseThrow(() -> new ResourceNotFoundException("Brand with id: " + id + " not found"));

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
        if (!brandRepository.existsById(id)) {
            throw new ResourceNotFoundException("Brand with id: " + id + " not found");
        }
        return carModelRepository.findAllByBrandId(id, pageable)
                .map(CarModelDto::fromEntity);
    }

    @Transactional
    public BrandSummaryDto create(CreateBrandCommand createBrandCommand) {
        if (brandRepository.existsByNameIgnoreCase(createBrandCommand.name().trim())) {
            throw new ResourceAlreadyExistsException("Brand: " + createBrandCommand.name() + " already exists in db");
        }

        Brand brandToSave = createBrandCommand.toEntity();

        return BrandSummaryDto.fromEntity(brandRepository.save(brandToSave));
    }

    @Transactional
    public BrandSummaryDto update(Long id, UpdateBrandCommand updateBrandCommand) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brand: " + id + " not found in db"));

        if (!brand.getVersion().equals(updateBrandCommand.version())) {
            throw new ObjectOptimisticLockingFailureException(Brand.class, id);
        }

        brand.setName(updateBrandCommand.name().trim());
        brand.setCountryOfOrigin(updateBrandCommand.countryOfOrigin());

        brandRepository.flush();

        return BrandSummaryDto.fromEntity(brand);

    }
}
