package com.theater.booking.repository;

import com.theater.booking.entity.ShowTiming;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ShowTimingRepository extends JpaRepository<ShowTiming, Long> {
    List<ShowTiming> findByShowDateTimeBetween(LocalDateTime start, LocalDateTime end);
    List<ShowTiming> findByMovieName(String movieName);
}
