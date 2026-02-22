package com.gsa.inventory.dto;

import java.time.Instant;
import java.util.List;
import java.util.Map;
import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Seat Inventory response object")
public class SeatInventoryResponse {

    @Schema(description = "Show ID", example = "101")
    private Long showId;

    @Schema(description = "List of seats")
    private List<SeatResponse> seats;

    @Schema(description = "Row category mapping")
    private Map<String, Set<String>> rowCategories;

    @Schema(description = "Inventory last updated time")
    private Instant updatedAt;
}
