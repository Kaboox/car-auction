package org.example.carauction.Brand;

import org.example.carauction.Brand.Model.Brand;
import org.example.carauction.Brand.Model.BrandDto;
import org.example.carauction.Brand.Model.BrandSummaryDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface BrandRepository extends JpaRepository<Brand, Long> {

    boolean existsByNameIgnoreCase(String name);

    @Query("""
    SELECT new org.example.carauction.Brand.Model.BrandSummaryDto(
     b.id, b.name, b.countryOfOrigin, b.version)
     FROM Brand b
""")
    Page<BrandSummaryDto> findAllSummary(Pageable pageable);

//    @Query("""
//    SELECT new org.example.carauction.Brand.Model.BrandSummaryDto (
//    b.id, b.name, b.countryOfOrigin, b.version
//    )
//    FROM Brand b
//    WHERE b.id = :id
//""")
//    Optional<BrandSummaryDto> findSummaryById(@Param("id") Long id);

    @EntityGraph(attributePaths = "carModels")
    Optional<Brand> findById(Long id);
}
