package org.example.carauction.Brand.Model;

import lombok.Builder;

@Builder
public record BrandSummaryDto(
        Long id,
        String name,
        String countryOfOrigin,
        long version
) {
    public static BrandSummaryDto fromEntity(Brand brand) {
        return BrandSummaryDto.builder()
                .id(brand.getId())
                .name(brand.getName())
                .countryOfOrigin(brand.getCountryOfOrigin())
                .version(brand.getVersion())
                .build();
    }
}
