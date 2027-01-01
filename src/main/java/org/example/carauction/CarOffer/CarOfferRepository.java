package org.example.carauction.CarOffer;

import org.example.carauction.CarOffer.Model.CarOffer;
import org.example.carauction.CarOffer.Model.CarOfferDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


public interface CarOfferRepository extends JpaRepository<CarOffer, Long> {

//    @EntityGraph(attributePaths = {"carModel", "carModel.brand"})
//    Page<CarOffer> findAll(Pageable pageable);

    @Query("""
    SELECT new org.example.carauction.CarOffer.Model.CarOfferDto(
    co.id, co.title, co.vin, co.productionYear, co.mileage, co.price, co.engine, co.accidentFree, co.status, co.createdAt, cm.id, cm.name, b.name 
    ) FROM CarOffer co
    JOIN co.carModel cm
    JOIN cm.brand b
""")
    Page<CarOfferDto> findAllAsDto(Pageable pageable);

    @Query("""
    SELECT new org.example.carauction.CarOffer.Model.CarOfferDto(
    co.id, co.title, co.vin, co.productionYear, co.mileage, co.price, co.engine, co.accidentFree, co.status, co.createdAt, cm.id, cm.name, b.name 
    ) FROM CarOffer co
    JOIN co.carModel cm
    JOIN cm.brand b
    WHERE co.id = :id
""")
    CarOfferDto findByIdAsDto(Long id);

    boolean existsByVinIgnoreCase(String vin);
}
