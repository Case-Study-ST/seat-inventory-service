package com.gsa.inventory.repository;

import java.util.Set;

public interface SeatInventoryCustomRepository {

    boolean bookSeats(Long showId, Set<Long> seatIds);
}
