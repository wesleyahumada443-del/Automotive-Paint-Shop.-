package gm.Automotive.Paint.Shop.infraestructure.persistence.mapper;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.ClientRequest;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response.ClientResponse;
import gm.Automotive.Paint.Shop.infraestructure.persistence.entities.ClientEntity;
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

    public Client toDomain(ClientRequest clientrequest){
        return Client.builder()
                .name(clientrequest.getName())
                .addres(clientrequest.getAddres())
                .phoneNumber(clientrequest.getPhoneNumber())
                .build();
    }

    public ClientResponse toResponse(Client client){
        ClientResponse clientResponse = new ClientResponse();

        clientResponse.setId(client.getId());
        clientResponse.setName(client.getName());
        clientResponse.setPhoneNumber(client.getPhoneNumber());
        clientResponse.setAddres(client.getAddres());

        return clientResponse;
    }
}
