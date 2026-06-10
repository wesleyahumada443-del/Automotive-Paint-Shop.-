package gm.Automotive.Paint.Shop.domain.model;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Work {

    private UUID id;
    private String description;
    private BigDecimal price;
    private LocalDate date;
    private UUID idVehicle;


    //public Work(LocalDate date,UUID idVehicle){
      //  this.date = date;
    //}
}
