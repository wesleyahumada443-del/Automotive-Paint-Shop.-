package gm.Automotive.Paint.Shop.infraestructure.adapter;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.domain.ports.out.ClientRepositoryOutPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.mapper.ClientMapper;
import gm.Automotive.Paint.Shop.infraestructure.persistence.repository.ClientRepositoryJpa;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ClientRepositoryAdapter implements ClientRepositoryOutPort {

    private final ClientRepositoryJpa clientRepositoryJpa;
    private final ClientMapper clientMapper;

    public ClientRepositoryAdapter(ClientRepositoryJpa clientRepositoryJpa, ClientMapper clientMapper) {
        this.clientRepositoryJpa = clientRepositoryJpa;
        this.clientMapper = clientMapper;
    }

    @Override
    public List<Client> listClients() {
        return clientRepositoryJpa.findAll()
                .stream()
                .map(clientMapper::toDomain)
                .toList();
    }

    @Override
    public Client saveClient(Client client){
        var clientEntity = clientRepositoryJpa.save(clientMapper.toEntity(client));
        return clientMapper.toDomain(clientEntity);
    }

    @Override
    public Optional<Client> findById(UUID id) {
        return clientRepositoryJpa.findById(id)
                .map(clientMapper::toDomain);
    }

    @Override
    public void deleteClientById(UUID id) {
        clientRepositoryJpa.deleteById(id);

    }
}
