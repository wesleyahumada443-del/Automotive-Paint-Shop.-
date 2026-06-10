package gm.Automotive.Paint.Shop.domain.model;

import lombok.*;

import java.util.List;
import java.util.UUID;
@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

public class Vehicle {

    private UUID id;
    private String model;
    private String carPlate;
    private String color;

    private UUID idClient;
    private List <Work> work;

}
