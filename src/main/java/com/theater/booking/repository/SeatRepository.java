package com.theater.booking.repository;

import com.theater.booking.entity.Seat;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface SeatRepository extends JpaRepository<Seat, Long> {
    List<Seat> findByIsAvailable(Boolean isAvailable);
    List<Seat> findByCategory(Seat.SeatCategory category);
    List<Seat> findByIsAvailableAndCategory(Boolean isAvailable, Seat.SeatCategory category);
}
