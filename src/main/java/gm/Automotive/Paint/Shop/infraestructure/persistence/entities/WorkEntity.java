package gm.Automotive.Paint.Shop.infraestructure.persistence.entities;


import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Entity
@Setter
@RequiredArgsConstructor
@Table(name = "work")
@Builder
@AllArgsConstructor

public class WorkEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String description;
    private String type; // todo crer enum de los servicios
    private BigDecimal price;
    private LocalDate date;
    private LocalDate endDate;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private VehicleEntity vehicle;

}