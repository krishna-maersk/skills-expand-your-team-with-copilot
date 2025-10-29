package com.theater.booking.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingRequest {
    
    @NotNull(message = "Seat ID is required")
    private Long seatId;
    
    @NotNull(message = "Show ID is required")
    private Long showId;
}
