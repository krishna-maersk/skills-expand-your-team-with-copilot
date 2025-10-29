package com.theater.booking.dto;

import com.theater.booking.entity.Seat.SeatCategory;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeatResponse {
    private Long id;
    private String seatNumber;
    private String rowNumber;
    private SeatCategory category;
    private Double price;
    private Boolean isAvailable;
}
