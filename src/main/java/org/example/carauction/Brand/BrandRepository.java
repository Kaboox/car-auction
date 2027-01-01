package org.example.carauction.Brand;

import org.example.carauction.Brand.Model.Brand;
import org.example.carauction.Brand.Model.BrandSummaryDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BrandRepository extends JpaRepository<Brand, Long> {

    boolean existsByNameIgnoreCase(String name);

    Page<BrandSummaryDto> findAllBy(Pageable pageable);

    @EntityGraph(attributePaths = "carModels")
    Optional<Brand> findById(Long id);
}
