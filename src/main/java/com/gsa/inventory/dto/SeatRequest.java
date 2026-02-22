package com.gsa.inventory.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
@Schema(description = "Seat definition inside inventory")
public class SeatRequest {

    @NotNull(message = "seatId is required")
    @Schema(description = "Unique seat identifier", example = "1")
    private Long seatId;

    @NotBlank(message = "rowName is required")
    @Schema(description = "Row name of the seat", example = "B")
    private String rowName;

    @NotNull(message = "seatNumber is required")
    @Schema(description = "Seat number within the row", example = "12")
    private Integer seatNumber;
}
