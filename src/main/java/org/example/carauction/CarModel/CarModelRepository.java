package org.example.carauction.CarModel;

import org.example.carauction.CarModel.Model.CarModel;
import org.example.carauction.CarModel.Model.CarModelDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Set;

public interface CarModelRepository extends JpaRepository<CarModel, Long> {

    boolean existsByNameIgnoreCase(String name);

    Page<CarModel> findAllByBrandId(Long id, Pageable pageable);

//    @Query("""
//    SELECT new org.example.carauction.CarModel.Model.CarModelDto (
//    c.id, c.name, c.segment, c.brand.id
//    )
//    FROM CarModel c
//    WHERE c.brand.id = :brandId
//    ORDER BY c.name ASC
//""")
//    Set<CarModelDto> findAllDtoByBrandId(@Param("brandId") Long brandId);
}
