package gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VehicleResponse {


    private String model;
    private String carPlate;
    private String color;
    private UUID idVehicle;
}
