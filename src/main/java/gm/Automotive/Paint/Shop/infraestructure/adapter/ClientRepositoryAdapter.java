package gm.Automotive.Paint.Shop.infraestructure.adapter;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.domain.ports.out.ClientRepositoryOutPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.ClientRequest;
import gm.Automotive.Paint.Shop.infraestructure.persistence.mapper.ClientMapper;
import gm.Automotive.Paint.Shop.infraestructure.persistence.repository.ClientRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class ClientRepositoryAdapter implements ClientRepositoryOutPort {

    private final ClientRepository clientRepository;
    private final ClientMapper clientMapper;

    public ClientRepositoryAdapter( ClientRepository clientRepository, ClientMapper clientMapper) {
        this.clientRepository = clientRepository;
        this.clientMapper = clientMapper;
    }

    @Override
    public List<Client> listClients() {
        return clientRepository.findAll()
                .stream()
                .map(clientMapper::toDomain)
                .toList();
    }

    @Override
    public Client saveClient(Client client) {
        var clientEntity = clientRepository.save(clientMapper.toEntity(client));
        return clientMapper.toDomain(clientEntity);
    }

    @Override
    public Optional<Client> findById(UUID id) {
        return clientRepository.findById(id)
                .map(clientMapper::toDomain);
    }

    @Override
    public void deleteClientById(UUID id) {
        clientRepository.deleteById(id);

    }
}
