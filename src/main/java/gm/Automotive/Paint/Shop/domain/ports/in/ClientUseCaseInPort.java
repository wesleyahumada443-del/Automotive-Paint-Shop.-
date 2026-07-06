package gm.Automotive.Paint.Shop.domain.ports.in;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.ClientRequest;

import java.util.List;
import java.util.UUID;

public interface ClientUseCaseInPort {
    Client createClient(Client client);

    Client findByClientId(UUID id);

    void deleteClient(UUID id);

    List<Client> listClient();
}
