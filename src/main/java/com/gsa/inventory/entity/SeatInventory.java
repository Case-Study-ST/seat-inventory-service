package com.gsa.inventory.entity;

import java.time.Instant;
import java.util.Map;
import java.util.Set;

import com.gsa.inventory.model.Seat;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "seat_inventory")
public class SeatInventory {

    @Id
    private String id;

    private Long showId;

    private Set<Seat> seats;

    // Example:
    // Premium -> [B, C, D]
    // Gold -> [E, F]
    private Map<String, Set<String>> rowCategories;

    private Instant createdAt;
    private Instant updatedAt;
}
