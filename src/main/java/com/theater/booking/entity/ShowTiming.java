package com.theater.booking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "show_timings")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ShowTiming {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String movieName;
    
    @Column(nullable = false)
    private LocalDateTime showDateTime;
    
    @Column(nullable = false)
    private Integer durationMinutes;
    
    @Column(nullable = false)
    private String screen;
}
