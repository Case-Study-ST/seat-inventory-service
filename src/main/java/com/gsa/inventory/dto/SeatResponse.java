package com.gsa.inventory.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@Schema(description = "Seat response object")
public class SeatResponse {

    @Schema(description = "Seat ID", example = "1")
    private Long seatId;

    @Schema(description = "Row name", example = "B")
    private String rowName;

    @Schema(description = "Seat number", example = "12")
    private Integer seatNumber;

    @Schema(description = "Seat status", example = "AVAILABLE")
    private String status;
}
