package org.example.carauction.CarOffer;

import org.example.carauction.CarOffer.Model.CarOffer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CarOfferRepository extends JpaRepository<CarOffer, Long> {

    @EntityGraph(attributePaths = {"carModel", "carModel.brand"})
    Page<CarOffer> findAll(Pageable pageable);
}
