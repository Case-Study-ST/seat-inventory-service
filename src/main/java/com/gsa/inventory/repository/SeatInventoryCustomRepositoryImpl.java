package com.gsa.inventory.repository;

import java.time.Instant;
import java.util.Set;

import com.gsa.inventory.entity.SeatInventory;
import com.mongodb.client.result.UpdateResult;
import lombok.RequiredArgsConstructor;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;
import org.springframework.data.mongodb.core.query.Update;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class SeatInventoryCustomRepositoryImpl
        implements SeatInventoryCustomRepository {

    private final MongoTemplate mongoTemplate;

    @Override
    public boolean bookSeats(Long showId, Set<Long> seatIds) {

        Query query = new Query();
        query.addCriteria(Criteria.where("showId").is(showId));

        // Ensure seats are NOT already BOOKED
        query.addCriteria(Criteria.where("seats")
                .elemMatch(
                        Criteria.where("seatId").in(seatIds)
                                .and("status").ne("BOOKED")
                ));

        Update update = new Update()
                .set("seats.$[elem].status", "BOOKED")
                .set("updatedAt", Instant.now());

        update.filterArray(
                Criteria.where("elem.seatId").in(seatIds)
        );

        UpdateResult result = mongoTemplate.updateFirst(
                query,
                update,
                SeatInventory.class
        );

        return result.getModifiedCount() > 0;
    }
}
