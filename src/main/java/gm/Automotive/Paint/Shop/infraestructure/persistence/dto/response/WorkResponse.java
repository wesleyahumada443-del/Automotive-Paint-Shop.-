package gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class WorkResponse {

    private UUID idWork;
    private String description;
    private LocalDate date;
    private UUID idVehicle;
    private BigDecimal price;
    
}
