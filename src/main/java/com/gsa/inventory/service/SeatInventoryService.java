package com.gsa.inventory.service;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.gsa.inventory.dto.CreateSeatInventoryRequest;
import com.gsa.inventory.dto.SeatInventoryResponse;
import com.gsa.inventory.dto.SeatResponse;
import com.gsa.inventory.dto.UpdateSeatStatusRequest;
import com.gsa.inventory.entity.SeatInventory;
import com.gsa.inventory.exception.SeatInventoryException;
import com.gsa.inventory.model.Seat;
import com.gsa.inventory.model.SeatStatus;
import com.gsa.inventory.repository.SeatInventoryRepository;

@Service
@RequiredArgsConstructor
public class SeatInventoryService {

    private final SeatInventoryRepository repository;

    public SeatInventoryResponse createInventory(CreateSeatInventoryRequest request) {

        if (repository.existsByShowId(request.getShowId())) {
            throw new SeatInventoryException("Inventory already exists");
        }

        SeatInventory inventory = new SeatInventory();
        inventory.setShowId(request.getShowId());
        inventory.setSeats(request.getSeats().stream()
                .map(s -> Seat.builder()
                        .seatId(s.getSeatId())
                        .rowName(s.getRowName())
                        .seatNumber(s.getSeatNumber())
                        .status(SeatStatus.AVAILABLE)
                        .build())
                .collect(Collectors.toSet()));
        inventory.setRowCategories(request.getRowCategories());
        inventory.setCreatedAt(Instant.now());
        inventory.setUpdatedAt(Instant.now());

        SeatInventory saved = repository.save(inventory);

        return mapToResponse(saved);
    }

    public SeatInventoryResponse getInventory(Long showId) {

        SeatInventory inventory = repository.findByShowId(showId)
                .orElseThrow(() -> new SeatInventoryException("Inventory not found"));

        return mapToResponse(inventory);
    }

    public void deleteInventory(Long showId) {
        repository.deleteByShowId(showId);
    }

    public void bookSeats(UpdateSeatStatusRequest request) {

        boolean success = repository.bookSeats(
                request.getShowId(),
                request.getSeatIds()
        );

        if (!success) {
            throw new SeatInventoryException("One or more seats already booked");
        }
    }

    // -----------------------
    // Mapper Method
    // -----------------------

    private SeatInventoryResponse mapToResponse(SeatInventory inventory) {

        List<SeatResponse> seatResponses = inventory.getSeats()
                .stream()
                .map(seat -> SeatResponse.builder()
                        .seatId(seat.getSeatId())
                        .rowName(seat.getRowName())
                        .seatNumber(seat.getSeatNumber())
                        .status(seat.getStatus().name())
                        .build())
                .collect(Collectors.toList());

        return SeatInventoryResponse.builder()
                .showId(inventory.getShowId())
                .seats(seatResponses)
                .rowCategories(inventory.getRowCategories())
                .updatedAt(inventory.getUpdatedAt())
                .build();
    }
}
