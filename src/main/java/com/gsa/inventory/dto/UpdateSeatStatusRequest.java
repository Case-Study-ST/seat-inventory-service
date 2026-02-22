package com.gsa.inventory.dto;

import java.util.List;
import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Request to mark seats as BOOKED for a show")
public class UpdateSeatStatusRequest {

    @NotNull(message = "showId is required")
    @Schema(description = "Show identifier", example = "101")
    private Long showId;

    @NotEmpty(message = "Seat IDs list cannot be empty")
    @Schema(description = "List of seat IDs to be marked as BOOKED",
            example = "[1,2,3]")
    private Set<Long> seatIds;
}
