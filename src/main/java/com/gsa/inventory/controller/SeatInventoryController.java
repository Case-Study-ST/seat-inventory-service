package com.gsa.inventory.controller;

import com.gsa.inventory.dto.CreateSeatInventoryRequest;
import com.gsa.inventory.dto.SeatInventoryResponse;
import com.gsa.inventory.dto.UpdateSeatStatusRequest;
import com.gsa.inventory.service.SeatInventoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/seat-inventory")
@RequiredArgsConstructor
@Tag(name = "Seat Inventory API",
        description = "Persistent seat state management per show")
public class SeatInventoryController {

    private final SeatInventoryService service;

    @Operation(summary = "Create seat inventory for a show")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Inventory created"),
            @ApiResponse(responseCode = "400", description = "Inventory already exists")
    })
    @PostMapping
    public ResponseEntity<SeatInventoryResponse> create(
            @Valid @RequestBody CreateSeatInventoryRequest request) {

        SeatInventoryResponse response = service.createInventory(request);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get seat inventory by showId")
    @GetMapping("/{showId}")
    public ResponseEntity<SeatInventoryResponse> get(
            @Parameter(description = "Show ID")
            @PathVariable Long showId) {

        SeatInventoryResponse response = service.getInventory(showId);
        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete inventory for a show")
    @DeleteMapping("/{showId}")
    public ResponseEntity<Void> delete(@PathVariable Long showId) {

        service.deleteInventory(showId);
        return ResponseEntity.noContent().build();
    }

    @Operation(summary = "Atomically mark seats as BOOKED")
    @PostMapping("/book")
    public ResponseEntity<String> bookSeats(
            @Valid @RequestBody UpdateSeatStatusRequest request) {

        service.bookSeats(request);
        return ResponseEntity.ok("Seats successfully booked");
    }
}
