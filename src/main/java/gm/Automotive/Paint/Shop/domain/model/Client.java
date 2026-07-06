package gm.Automotive.Paint.Shop.domain.model;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Client {

    private UUID id;
    private String name;
    private int phoneNumber;
    private String addres;
    }

