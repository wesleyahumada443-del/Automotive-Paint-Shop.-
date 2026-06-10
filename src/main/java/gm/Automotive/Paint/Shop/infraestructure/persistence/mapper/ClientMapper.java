package gm.Automotive.Paint.Shop.infraestructure.persistence.mapper;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.infraestructure.entities.ClientEntity;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toDomain(ClientEntity clientEntity){
        return new Client(
                clientEntity.getId(),
                clientEntity.getName(),
                clientEntity.getPhoneNumber(),
                clientEntity.getAddres());
    }

    public ClientEntity toEntity(Client client){

        ClientEntity client1 = new ClientEntity();

        client1.setId(client.getId());
        client1.setName(client.getName());
        client1.setPhoneNumber(client.getPhoneNumber());
        client1.setAddres(client.getAddres());

        return client1;
    }
}
