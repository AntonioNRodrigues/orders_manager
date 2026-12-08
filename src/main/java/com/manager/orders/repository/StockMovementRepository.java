package com.manager.orders.repository;

import com.manager.orders.models.entities.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StockMovementRepository extends JpaRepository<StockMovement, Long> {

    Optional<StockMovement> findFirstByItemIdOrderByCreationDateDesc(Long itemId);

}
