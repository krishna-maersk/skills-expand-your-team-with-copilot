package com.theater.booking.controller;

import com.theater.booking.dto.SeatResponse;
import com.theater.booking.entity.Seat.SeatCategory;
import com.theater.booking.service.SeatService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/seats")
@RequiredArgsConstructor
@SecurityRequirement(name = "basicAuth")
@Tag(name = "Seats", description = "Endpoints for managing and viewing seats")
public class SeatController {

    private final SeatService seatService;

    @GetMapping
    @Operation(summary = "Get all seats", description = "Returns a list of all seats in the theater")
    public ResponseEntity<List<SeatResponse>> getAllSeats() {
        return ResponseEntity.ok(seatService.getAllSeats());
    }

    @GetMapping("/available")
    @Operation(summary = "Get available seats", description = "Returns a list of all available seats")
    public ResponseEntity<List<SeatResponse>> getAvailableSeats(
            @Parameter(description = "Filter by seat category (VIP or REGULAR)")
            @RequestParam(required = false) SeatCategory category) {
        
        if (category != null) {
            return ResponseEntity.ok(seatService.getAvailableSeatsByCategory(category));
        }
        return ResponseEntity.ok(seatService.getAllAvailableSeats());
    }
}
