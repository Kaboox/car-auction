package org.example.carauction.Brand;

import lombok.RequiredArgsConstructor;
import org.example.carauction.Brand.Model.Brand;
import org.example.carauction.Brand.Model.BrandDto;
import org.example.carauction.Brand.Model.BrandSummaryDto;
import org.example.carauction.Brand.Model.CreateBrandCommand;
import org.example.carauction.Brand.Model.UpdateBrandCommand;
import org.example.carauction.common.exception.AuctionException;
import org.example.carauction.common.exception.ResourceAlreadyExistsException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class BrandService {
    private final BrandRepository brandRepository;

    @Transactional(readOnly = true)
    public Page<BrandSummaryDto> getAll(Pageable pageable) {
        return brandRepository.findAll(pageable)
                .map(BrandSummaryDto::fromEntity);
    }

    @Transactional(readOnly = true)
    public BrandDto getBrand(Long id) {
        return brandRepository.findById(id)
                .map(BrandDto::fromEntity)
                .orElseThrow(() -> new AuctionException(""));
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
