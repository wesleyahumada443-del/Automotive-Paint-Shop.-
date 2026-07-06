package gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class VehicleRequest {

    private UUID id;
    private String model;
    private String carPlate;
    private String color;
}
