package com.theater.booking.service;

import com.theater.booking.dto.SeatResponse;
import com.theater.booking.entity.Seat;
import com.theater.booking.entity.Seat.SeatCategory;
import com.theater.booking.exception.ResourceNotFoundException;
import com.theater.booking.repository.SeatRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SeatServiceTest {

    @Mock
    private SeatRepository seatRepository;

    @InjectMocks
    private SeatService seatService;

    private Seat vipSeat;
    private Seat regularSeat;

    @BeforeEach
    void setUp() {
        vipSeat = new Seat();
        vipSeat.setId(1L);
        vipSeat.setSeatNumber("1");
        vipSeat.setRowNumber("A");
        vipSeat.setCategory(SeatCategory.VIP);
        vipSeat.setPrice(500.0);
        vipSeat.setIsAvailable(true);

        regularSeat = new Seat();
        regularSeat.setId(2L);
        regularSeat.setSeatNumber("1");
        regularSeat.setRowNumber("C");
        regularSeat.setCategory(SeatCategory.REGULAR);
        regularSeat.setPrice(250.0);
        regularSeat.setIsAvailable(true);
    }

    @Test
    void getAllAvailableSeats_Success() {
        // Arrange
        when(seatRepository.findByIsAvailable(true)).thenReturn(Arrays.asList(vipSeat, regularSeat));

        // Act
        List<SeatResponse> result = seatService.getAllAvailableSeats();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
        verify(seatRepository).findByIsAvailable(true);
    }

    @Test
    void getAvailableSeatsByCategory_VIP_Success() {
        // Arrange
        when(seatRepository.findByIsAvailableAndCategory(true, SeatCategory.VIP))
                .thenReturn(Arrays.asList(vipSeat));

        // Act
        List<SeatResponse> result = seatService.getAvailableSeatsByCategory(SeatCategory.VIP);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(SeatCategory.VIP, result.get(0).getCategory());
        verify(seatRepository).findByIsAvailableAndCategory(true, SeatCategory.VIP);
    }

    @Test
    void getAvailableSeatsByCategory_Regular_Success() {
        // Arrange
        when(seatRepository.findByIsAvailableAndCategory(true, SeatCategory.REGULAR))
                .thenReturn(Arrays.asList(regularSeat));

        // Act
        List<SeatResponse> result = seatService.getAvailableSeatsByCategory(SeatCategory.REGULAR);

        // Assert
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(SeatCategory.REGULAR, result.get(0).getCategory());
    }

    @Test
    void findById_Success() {
        // Arrange
        when(seatRepository.findById(1L)).thenReturn(Optional.of(vipSeat));

        // Act
        Seat result = seatService.findById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("A", result.getRowNumber());
    }

    @Test
    void findById_NotFound_ThrowsException() {
        // Arrange
        when(seatRepository.findById(999L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(ResourceNotFoundException.class, () -> seatService.findById(999L));
    }

    @Test
    void getAllSeats_Success() {
        // Arrange
        when(seatRepository.findAll()).thenReturn(Arrays.asList(vipSeat, regularSeat));

        // Act
        List<SeatResponse> result = seatService.getAllSeats();

        // Assert
        assertNotNull(result);
        assertEquals(2, result.size());
    }
}
