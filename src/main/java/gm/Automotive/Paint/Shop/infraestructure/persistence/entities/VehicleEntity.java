package gm.Automotive.Paint.Shop.infraestructure.persistence.entities;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Entity
@Setter
@RequiredArgsConstructor
@Table(name = "vehicle")
@Builder
@AllArgsConstructor
public class VehicleEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String model;
    private String carPlate;
    private String color;


    @ManyToOne
    @JoinColumn(name = "client_id")
    private ClientEntity client;

    @OneToMany(mappedBy = "vehicle")
    private List<WorkEntity> works;

}
