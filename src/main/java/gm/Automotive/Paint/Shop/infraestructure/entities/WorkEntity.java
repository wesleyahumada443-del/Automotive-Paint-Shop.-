package gm.Automotive.Paint.Shop.infraestructure.entities;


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
    private BigDecimal price;
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "vehicle_id")
    private VehicleEntity vehicle;

}




