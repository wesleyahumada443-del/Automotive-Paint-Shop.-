package gm.Automotive.Paint.Shop.domain.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Client {

    private UUID id;
    private String name;
    private int phoneNumber;
    private String addres;


    }

