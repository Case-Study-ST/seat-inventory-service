package com.gsa.inventory.repository;

import java.util.Optional;

import com.gsa.inventory.entity.SeatInventory;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface SeatInventoryRepository
        extends MongoRepository<SeatInventory, String>,
        SeatInventoryCustomRepository {

    Optional<SeatInventory> findByShowId(Long showId);

    boolean existsByShowId(Long showId);

    void deleteByShowId(Long showId);
}
