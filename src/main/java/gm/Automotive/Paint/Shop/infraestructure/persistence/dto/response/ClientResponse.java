package gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ClientResponse {

    private UUID id;
    private String name;
    private int phoneNumber;
    private String addres;

}
