package com.theater.booking.service;

import com.theater.booking.dto.BookingRequest;
import com.theater.booking.dto.BookingResponse;
import com.theater.booking.entity.Booking;
import com.theater.booking.entity.Booking.BookingStatus;
import com.theater.booking.entity.Seat;
import com.theater.booking.entity.ShowTiming;
import com.theater.booking.entity.User;
import com.theater.booking.exception.BookingException;
import com.theater.booking.exception.ResourceNotFoundException;
import com.theater.booking.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final SeatService seatService;
    private final ShowTimingService showTimingService;
    private final UserService userService;

    @Transactional
    public BookingResponse createBooking(BookingRequest request) {
        // Get current authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username);

        // Validate seat and show
        Seat seat = seatService.findById(request.getSeatId());
        ShowTiming showTiming = showTimingService.findById(request.getShowId());

        // Check if seat is available
        if (!seat.getIsAvailable()) {
            throw new BookingException("Seat is not available");
        }

        // Create booking
        Booking booking = new Booking();
        booking.setUser(user);
        booking.setSeat(seat);
        booking.setShowTiming(showTiming);
        booking.setStatus(BookingStatus.CONFIRMED);

        // Mark seat as unavailable
        seat.setIsAvailable(false);
        seatService.saveSeat(seat);

        // Save booking
        booking = bookingRepository.save(booking);

        return convertToResponse(booking);
    }

    @Transactional
    public BookingResponse cancelBooking(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));

        // Verify current user owns this booking
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        
        if (!booking.getUser().getUsername().equals(username)) {
            throw new BookingException("You are not authorized to cancel this booking");
        }

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new BookingException("Booking is already cancelled");
        }

        // Cancel booking
        booking.setStatus(BookingStatus.CANCELLED);
        booking.setCancellationTime(LocalDateTime.now());

        // Mark seat as available
        Seat seat = booking.getSeat();
        seat.setIsAvailable(true);
        seatService.saveSeat(seat);

        booking = bookingRepository.save(booking);

        return convertToResponse(booking);
    }

    public BookingResponse getBookingStatus(Long bookingId) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id: " + bookingId));

        return convertToResponse(booking);
    }

    public List<BookingResponse> getUserBookings() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String username = authentication.getName();
        User user = userService.findByUsername(username);

        return bookingRepository.findByUserId(user.getId()).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    private BookingResponse convertToResponse(Booking booking) {
        return new BookingResponse(
                booking.getId(),
                booking.getUser().getId(),
                booking.getUser().getUsername(),
                booking.getSeat().getId(),
                booking.getSeat().getSeatNumber(),
                booking.getSeat().getRowNumber(),
                booking.getSeat().getCategory().toString(),
                booking.getShowTiming().getId(),
                booking.getShowTiming().getMovieName(),
                booking.getShowTiming().getShowDateTime(),
                booking.getStatus(),
                booking.getBookingTime(),
                booking.getCancellationTime(),
                booking.getSeat().getPrice()
        );
    }
}
