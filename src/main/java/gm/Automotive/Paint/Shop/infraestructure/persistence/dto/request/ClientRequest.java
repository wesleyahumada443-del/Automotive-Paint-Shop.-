package gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request;

import lombok.*;

@Getter
@Setter
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class ClientRequest{

    private String name;
    private int phoneNumber;
    private String addres;
}
