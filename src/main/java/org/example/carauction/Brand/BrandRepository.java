package org.example.carauction.Brand;

import org.example.carauction.Brand.Model.Brand;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface BrandRepository extends JpaRepository<Brand, Long> {

    boolean existsByNameIgnoreCase(String name);

    @EntityGraph(attributePaths = "carModels")
    Optional<Brand> findById(Long id);
}
