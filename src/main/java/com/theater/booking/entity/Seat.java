package com.theater.booking.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "seats")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Seat {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String seatNumber;
    
    @Column(nullable = false)
    private String rowNumber;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatCategory category;
    
    @Column(nullable = false)
    private Double price;
    
    @Column(nullable = false)
    private Boolean isAvailable = true;
    
    public enum SeatCategory {
        VIP,
        REGULAR
    }
}
