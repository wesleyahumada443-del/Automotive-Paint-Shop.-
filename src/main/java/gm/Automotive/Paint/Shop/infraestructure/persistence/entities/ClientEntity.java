package gm.Automotive.Paint.Shop.infraestructure.persistence.entities;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;
import java.util.UUID;

@Getter
@Entity
@Setter
@RequiredArgsConstructor
@Table(name = "client")
@Builder
@AllArgsConstructor
public class ClientEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private  String name;
    private int phoneNumber;
    private String addres;


    @OneToMany(mappedBy = "client")
    private List<VehicleEntity> vehicles;
}
