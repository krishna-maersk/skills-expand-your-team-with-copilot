package com.theater.booking.config;

import com.theater.booking.entity.Seat;
import com.theater.booking.entity.Seat.SeatCategory;
import com.theater.booking.entity.ShowTiming;
import com.theater.booking.entity.User;
import com.theater.booking.repository.SeatRepository;
import com.theater.booking.repository.ShowTimingRepository;
import com.theater.booking.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final SeatRepository seatRepository;
    private final ShowTimingRepository showTimingRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        // Create demo users
        if (userRepository.count() == 0) {
            User user1 = new User();
            user1.setUsername("john");
            user1.setPassword(passwordEncoder.encode("password123"));
            user1.setEmail("john@example.com");
            user1.setRole("ROLE_USER");
            userRepository.save(user1);

            User admin = new User();
            admin.setUsername("admin");
            admin.setPassword(passwordEncoder.encode("admin123"));
            admin.setEmail("admin@example.com");
            admin.setRole("ROLE_ADMIN");
            userRepository.save(admin);
        }

        // Create seats
        if (seatRepository.count() == 0) {
            // VIP Seats - Row A
            for (int i = 1; i <= 10; i++) {
                Seat seat = new Seat();
                seat.setSeatNumber(String.valueOf(i));
                seat.setRowNumber("A");
                seat.setCategory(SeatCategory.VIP);
                seat.setPrice(500.0);
                seat.setIsAvailable(true);
                seatRepository.save(seat);
            }

            // VIP Seats - Row B
            for (int i = 1; i <= 10; i++) {
                Seat seat = new Seat();
                seat.setSeatNumber(String.valueOf(i));
                seat.setRowNumber("B");
                seat.setCategory(SeatCategory.VIP);
                seat.setPrice(500.0);
                seat.setIsAvailable(true);
                seatRepository.save(seat);
            }

            // Regular Seats - Row C
            for (int i = 1; i <= 15; i++) {
                Seat seat = new Seat();
                seat.setSeatNumber(String.valueOf(i));
                seat.setRowNumber("C");
                seat.setCategory(SeatCategory.REGULAR);
                seat.setPrice(250.0);
                seat.setIsAvailable(true);
                seatRepository.save(seat);
            }

            // Regular Seats - Row D
            for (int i = 1; i <= 15; i++) {
                Seat seat = new Seat();
                seat.setSeatNumber(String.valueOf(i));
                seat.setRowNumber("D");
                seat.setCategory(SeatCategory.REGULAR);
                seat.setPrice(250.0);
                seat.setIsAvailable(true);
                seatRepository.save(seat);
            }

            // Regular Seats - Row E
            for (int i = 1; i <= 15; i++) {
                Seat seat = new Seat();
                seat.setSeatNumber(String.valueOf(i));
                seat.setRowNumber("E");
                seat.setCategory(SeatCategory.REGULAR);
                seat.setPrice(200.0);
                seat.setIsAvailable(true);
                seatRepository.save(seat);
            }
        }

        // Create show timings
        if (showTimingRepository.count() == 0) {
            ShowTiming show1 = new ShowTiming();
            show1.setMovieName("The Matrix");
            show1.setShowDateTime(LocalDateTime.now().plusDays(1).withHour(18).withMinute(0));
            show1.setDurationMinutes(136);
            show1.setScreen("Screen 1");
            showTimingRepository.save(show1);

            ShowTiming show2 = new ShowTiming();
            show2.setMovieName("The Matrix");
            show2.setShowDateTime(LocalDateTime.now().plusDays(1).withHour(21).withMinute(30));
            show2.setDurationMinutes(136);
            show2.setScreen("Screen 1");
            showTimingRepository.save(show2);

            ShowTiming show3 = new ShowTiming();
            show3.setMovieName("Inception");
            show3.setShowDateTime(LocalDateTime.now().plusDays(2).withHour(15).withMinute(0));
            show3.setDurationMinutes(148);
            show3.setScreen("Screen 2");
            showTimingRepository.save(show3);

            ShowTiming show4 = new ShowTiming();
            show4.setMovieName("Inception");
            show4.setShowDateTime(LocalDateTime.now().plusDays(2).withHour(19).withMinute(0));
            show4.setDurationMinutes(148);
            show4.setScreen("Screen 2");
            showTimingRepository.save(show4);

            ShowTiming show5 = new ShowTiming();
            show5.setMovieName("Interstellar");
            show5.setShowDateTime(LocalDateTime.now().plusDays(3).withHour(17).withMinute(0));
            show5.setDurationMinutes(169);
            show5.setScreen("Screen 3");
            showTimingRepository.save(show5);
        }
    }
}
