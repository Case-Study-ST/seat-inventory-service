package com.gsa.inventory.dto;

import java.util.Map;
import java.util.Set;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Request to create seat inventory for a show")
public class CreateSeatInventoryRequest {

    @NotNull(message = "showId is required")
    @Schema(description = "Unique show identifier", example = "101")
    private Long showId;

    @NotEmpty(message = "Seats list cannot be empty")
    @Valid
    @Schema(description = "List of seats for this show")
    private Set<SeatRequest> seats;

    @NotEmpty(message = "Row categories mapping cannot be empty")
    @Schema(
            description = """
                    Dynamic row category mapping.
                    Example:
                    Premium -> [B, C, D]
                    Gold -> [E, F]
                    """
    )
    private Map<String, Set<String>> rowCategories;
}
