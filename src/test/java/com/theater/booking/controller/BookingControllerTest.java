package com.theater.booking.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.theater.booking.dto.BookingRequest;
import com.theater.booking.dto.BookingResponse;
import com.theater.booking.entity.Booking.BookingStatus;
import com.theater.booking.service.BookingService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.csrf;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(BookingController.class)
@AutoConfigureMockMvc
class BookingControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private BookingService bookingService;

    @Test
    @WithMockUser(username = "testuser")
    void createBooking_Success() throws Exception {
        // Arrange
        BookingRequest request = new BookingRequest(1L, 1L);
        BookingResponse response = new BookingResponse(
                1L, 1L, "testuser", 1L, "1", "A", "VIP",
                1L, "Test Movie", LocalDateTime.now(),
                BookingStatus.CONFIRMED, LocalDateTime.now(), null, 500.0
        );
        
        when(bookingService.createBooking(any(BookingRequest.class))).thenReturn(response);

        // Act & Assert
        mockMvc.perform(post("/api/bookings")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.username").value("testuser"))
                .andExpect(jsonPath("$.status").value("CONFIRMED"));
    }

    @Test
    @WithMockUser(username = "testuser")
    void cancelBooking_Success() throws Exception {
        // Arrange
        BookingResponse response = new BookingResponse(
                1L, 1L, "testuser", 1L, "1", "A", "VIP",
                1L, "Test Movie", LocalDateTime.now(),
                BookingStatus.CANCELLED, LocalDateTime.now(), LocalDateTime.now(), 500.0
        );
        
        when(bookingService.cancelBooking(1L)).thenReturn(response);

        // Act & Assert
        mockMvc.perform(put("/api/bookings/1/cancel")
                .with(csrf()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("CANCELLED"));
    }

    @Test
    @WithMockUser(username = "testuser")
    void getBookingStatus_Success() throws Exception {
        // Arrange
        BookingResponse response = new BookingResponse(
                1L, 1L, "testuser", 1L, "1", "A", "VIP",
                1L, "Test Movie", LocalDateTime.now(),
                BookingStatus.CONFIRMED, LocalDateTime.now(), null, 500.0
        );
        
        when(bookingService.getBookingStatus(1L)).thenReturn(response);

        // Act & Assert
        mockMvc.perform(get("/api/bookings/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.status").value("CONFIRMED"));
    }

    @Test
    @WithMockUser(username = "testuser")
    void getUserBookings_Success() throws Exception {
        // Arrange
        BookingResponse response = new BookingResponse(
                1L, 1L, "testuser", 1L, "1", "A", "VIP",
                1L, "Test Movie", LocalDateTime.now(),
                BookingStatus.CONFIRMED, LocalDateTime.now(), null, 500.0
        );
        
        when(bookingService.getUserBookings()).thenReturn(Arrays.asList(response));

        // Act & Assert
        mockMvc.perform(get("/api/bookings/my-bookings"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].username").value("testuser"));
    }

    @Test
    void createBooking_Unauthorized() throws Exception {
        // Arrange
        BookingRequest request = new BookingRequest(1L, 1L);

        // Act & Assert
        mockMvc.perform(post("/api/bookings")
                .with(csrf())
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isForbidden());
    }
}
