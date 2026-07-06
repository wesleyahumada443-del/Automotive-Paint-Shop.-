package gm.Automotive.Paint.Shop.domain.ports.out;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.ClientRequest;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Component
public interface ClientRepositoryOutPort {

    List<Client> listClients();
    Client saveClient(Client client);
    Optional <Client> findById(UUID id);
    void deleteClientById(UUID id);
}
