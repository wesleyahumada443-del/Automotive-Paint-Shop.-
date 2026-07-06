package gm.Automotive.Paint.Shop.aplication;

import gm.Automotive.Paint.Shop.domain.exceptions.ClientException;
import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.domain.ports.in.ClientUseCaseInPort;
import gm.Automotive.Paint.Shop.domain.ports.out.ClientRepositoryOutPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.ClientRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

/**
 * This class is responsible for the implement de business logic.
 *
 * @author Wesley Ahumada
 */

@Component
@RequiredArgsConstructor
@Log4j2
public class ClientUseCase implements ClientUseCaseInPort {

    private final ClientRepositoryOutPort clientRepositoryOutPort;

    @Override
    public Client createClient(Client client) {
        if (client.getName() == null){
            throw new ClientException("The Name of Client cannot be null"); //TODO VALIDAR DESDE EL REQUEST
        }

        if(client.getAddres() == null){
            throw new ClientException("The Addres cannot be null");
        }

        if(client.getPhoneNumber()<12){
            throw  new ClientException("The Phone number must have 11 characters"); //TODO VALIDAR
        }

/*        var client1 = new Client();

        client1.setAddres(client.getAddres());
        client1.setName(client.getName());
        client1.setPhoneNumber(client.getPhoneNumber());*/

        return clientRepositoryOutPort.saveClient(client);
    }

    @Override
    public Client findByClientId(UUID id) {
        if(id == null){
            throw new ClientException("The Id cannot be null");
        }

        Client busqueda = clientRepositoryOutPort.findById(id)
                .orElseThrow(() -> new ClientException("The client was not found") );
         return busqueda;
    }

    @Override
    public void deleteClient(UUID id) {
        if (id == null){
            throw new ClientException("The Id cannot be null");
        }
        clientRepositoryOutPort.deleteClientById(id);

    }

    @Override
    public List<Client> listClient() {
        return clientRepositoryOutPort.listClients();
    }
}
