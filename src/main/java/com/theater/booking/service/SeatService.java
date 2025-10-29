package com.theater.booking.service;

import com.theater.booking.dto.SeatResponse;
import com.theater.booking.entity.Seat;
import com.theater.booking.entity.Seat.SeatCategory;
import com.theater.booking.exception.ResourceNotFoundException;
import com.theater.booking.repository.SeatRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SeatService {

    private final SeatRepository seatRepository;

    public List<SeatResponse> getAllAvailableSeats() {
        return seatRepository.findByIsAvailable(true).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<SeatResponse> getAvailableSeatsByCategory(SeatCategory category) {
        return seatRepository.findByIsAvailableAndCategory(true, category).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public List<SeatResponse> getAllSeats() {
        return seatRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public Seat findById(Long id) {
        return seatRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Seat not found with id: " + id));
    }

    public Seat saveSeat(Seat seat) {
        return seatRepository.save(seat);
    }

    private SeatResponse convertToResponse(Seat seat) {
        return new SeatResponse(
                seat.getId(),
                seat.getSeatNumber(),
                seat.getRowNumber(),
                seat.getCategory(),
                seat.getPrice(),
                seat.getIsAvailable()
        );
    }
}
