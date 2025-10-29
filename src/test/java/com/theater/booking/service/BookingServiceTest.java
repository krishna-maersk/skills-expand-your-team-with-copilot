package com.theater.booking.service;

import com.theater.booking.dto.BookingRequest;
import com.theater.booking.dto.BookingResponse;
import com.theater.booking.entity.Booking;
import com.theater.booking.entity.Booking.BookingStatus;
import com.theater.booking.entity.Seat;
import com.theater.booking.entity.Seat.SeatCategory;
import com.theater.booking.entity.ShowTiming;
import com.theater.booking.entity.User;
import com.theater.booking.exception.BookingException;
import com.theater.booking.exception.ResourceNotFoundException;
import com.theater.booking.repository.BookingRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;

import java.time.LocalDateTime;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceTest {

    @Mock
    private BookingRepository bookingRepository;

    @Mock
    private SeatService seatService;

    @Mock
    private ShowTimingService showTimingService;

    @Mock
    private UserService userService;

    @Mock
    private SecurityContext securityContext;

    @Mock
    private Authentication authentication;

    @InjectMocks
    private BookingService bookingService;

    private User testUser;
    private Seat testSeat;
    private ShowTiming testShow;
    private Booking testBooking;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId(1L);
        testUser.setUsername("testuser");
        testUser.setEmail("test@example.com");
        testUser.setRole("ROLE_USER");

        testSeat = new Seat();
        testSeat.setId(1L);
        testSeat.setSeatNumber("1");
        testSeat.setRowNumber("A");
        testSeat.setCategory(SeatCategory.VIP);
        testSeat.setPrice(500.0);
        testSeat.setIsAvailable(true);

        testShow = new ShowTiming();
        testShow.setId(1L);
        testShow.setMovieName("Test Movie");
        testShow.setShowDateTime(LocalDateTime.now().plusDays(1));
        testShow.setDurationMinutes(120);
        testShow.setScreen("Screen 1");

        testBooking = new Booking();
        testBooking.setId(1L);
        testBooking.setUser(testUser);
        testBooking.setSeat(testSeat);
        testBooking.setShowTiming(testShow);
        testBooking.setStatus(BookingStatus.CONFIRMED);
        testBooking.setBookingTime(LocalDateTime.now());

        SecurityContextHolder.setContext(securityContext);
    }

    @Test
    void createBooking_Success() {
        // Arrange
        BookingRequest request = new BookingRequest(1L, 1L);
        
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(testUser);
        when(seatService.findById(1L)).thenReturn(testSeat);
        when(showTimingService.findById(1L)).thenReturn(testShow);
        when(bookingRepository.save(any(Booking.class))).thenReturn(testBooking);

        // Act
        BookingResponse result = bookingService.createBooking(request);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("testuser", result.getUsername());
        assertEquals(BookingStatus.CONFIRMED, result.getStatus());
        verify(seatService).saveSeat(any(Seat.class));
        verify(bookingRepository).save(any(Booking.class));
    }

    @Test
    void createBooking_SeatNotAvailable_ThrowsException() {
        // Arrange
        BookingRequest request = new BookingRequest(1L, 1L);
        testSeat.setIsAvailable(false);
        
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("testuser");
        when(userService.findByUsername("testuser")).thenReturn(testUser);
        when(seatService.findById(1L)).thenReturn(testSeat);
        when(showTimingService.findById(1L)).thenReturn(testShow);

        // Act & Assert
        assertThrows(BookingException.class, () -> bookingService.createBooking(request));
        verify(bookingRepository, never()).save(any(Booking.class));
    }

    @Test
    void cancelBooking_Success() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(testBooking));
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("testuser");
        when(bookingRepository.save(any(Booking.class))).thenReturn(testBooking);

        // Act
        BookingResponse result = bookingService.cancelBooking(1L);

        // Assert
        assertNotNull(result);
        verify(seatService).saveSeat(any(Seat.class));
        verify(bookingRepository).save(any(Booking.class));
    }

    @Test
    void cancelBooking_BookingNotFound_ThrowsException() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> bookingService.cancelBooking(1L));
    }

    @Test
    void cancelBooking_AlreadyCancelled_ThrowsException() {
        // Arrange
        testBooking.setStatus(BookingStatus.CANCELLED);
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(testBooking));
        when(securityContext.getAuthentication()).thenReturn(authentication);
        when(authentication.getName()).thenReturn("testuser");

        // Act & Assert
        assertThrows(BookingException.class, () -> bookingService.cancelBooking(1L));
    }

    @Test
    void getBookingStatus_Success() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.of(testBooking));

        // Act
        BookingResponse result = bookingService.getBookingStatus(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals(BookingStatus.CONFIRMED, result.getStatus());
    }

    @Test
    void getBookingStatus_BookingNotFound_ThrowsException() {
        // Arrange
        when(bookingRepository.findById(1L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> bookingService.getBookingStatus(1L));
    }
}
