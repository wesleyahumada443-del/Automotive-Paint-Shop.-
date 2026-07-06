package gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class WorkRequest {

    private String description;
    private LocalDate date;
    private BigDecimal price;
    private UUID idVehicle;
}
