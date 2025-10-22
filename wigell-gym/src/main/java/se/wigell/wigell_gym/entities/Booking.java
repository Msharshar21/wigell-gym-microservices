package se.wigell.wigell_gym.entities;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;
    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private BookingStatus status;

    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Workout workout;

    private double totalPriceSek;
    private double totalPriceEur;

}