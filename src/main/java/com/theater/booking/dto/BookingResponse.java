package com.theater.booking.dto;

import com.theater.booking.entity.Booking.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class BookingResponse {
    private Long id;
    private Long userId;
    private String username;
    private Long seatId;
    private String seatNumber;
    private String rowNumber;
    private String seatCategory;
    private Long showId;
    private String movieName;
    private LocalDateTime showDateTime;
    private BookingStatus status;
    private LocalDateTime bookingTime;
    private LocalDateTime cancellationTime;
    private Double price;
}
