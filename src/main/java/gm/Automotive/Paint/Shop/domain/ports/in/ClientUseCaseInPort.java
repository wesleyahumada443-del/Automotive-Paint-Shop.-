package gm.Automotive.Paint.Shop.domain.ports.in;

import gm.Automotive.Paint.Shop.domain.model.Client;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ClientUseCaseInPort {
    Client createClient(Client client);

    Client findByClientId(UUID id);

    void deleteClient(UUID id);

    List<Client> listClient();
}
