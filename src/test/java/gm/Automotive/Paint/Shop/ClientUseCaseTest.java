package gm.Automotive.Paint.Shop;


import gm.Automotive.Paint.Shop.aplication.ClientUseCase;
import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.domain.ports.out.ClientRepositoryOutPort;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;



@Slf4j
@ExtendWith(MockitoExtension.class)
public class ClientUseCaseTest {

    @Mock
    ClientRepositoryOutPort clientRepositoryOutPort;

    @InjectMocks
    ClientUseCase clientUseCase;

    @Test
    void debeCrearUnClienteExitosamente(){

        var client = new Client();
        client.setId(UUID.randomUUID());
        client.setName("Keiner Rambao");
        client.setPhoneNumber(1234567890);
        client.setAddres("El Barraqueta.");

        when(clientRepositoryOutPort.saveClient(client))
        .thenReturn(client);

        clientUseCase.createClient(client);

        ArgumentCaptor<Client>  captor = ArgumentCaptor.forClass(Client.class);

        verify(clientRepositoryOutPort).saveClient(captor.capture());

        var clientValue = captor.getValue();

        log.info("qwertyui");
         assertEquals("Keiner Rambao", clientValue.getName());
         assertEquals(1234567890, clientValue.getPhoneNumber());
         assertEquals("El Barraqueta.", clientValue.getAddres());


         verify(clientRepositoryOutPort).saveClient(any());

    }


    @Test
    void debeBuscarUnCLienteExitosamente(){

        UUID id = UUID.randomUUID();

        var client = new Client();
        client.setId(id);
        client.setName("Wesley Ahumada");
        client.setAddres("Barcelona");
        client.setPhoneNumber(1234567890);

        when(clientRepositoryOutPort.findById(id))
                .thenReturn(Optional.of(client));

        Client resultado =  clientUseCase.findByClientId(id);

        assertEquals(id, resultado.getId());
        assertEquals("Wesley Ahumada", resultado.getName());
        assertEquals("Barcelona", resultado.getAddres());
        assertEquals(1234567890, resultado.getPhoneNumber());

        verify(clientRepositoryOutPort).findById(id);

    }

    @Test
    void debeListarClientesExitosamente(){

        UUID id1 = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();

        var client1 = Client.builder()
                .id(id1)
                .name("Wesley Ahumada")
                .phoneNumber(1234567890)
                .addres("Barcelona")
                .build();

        var client2 = Client.builder()
                .id(id2)
                .name("Anuel")
                .phoneNumber(304753983)
                .addres("Puerto Rico")
                .build();

        var list = List.of(client1, client2);

        when(clientRepositoryOutPort.listClients()).thenReturn(list);

        List<Client> resultado = clientUseCase.listClient();


        assertEquals(id1, resultado.getFirst().getId());
        assertEquals("Wesley Ahumada", resultado.getFirst().getName());
        assertEquals(1234567890, resultado.getFirst().getPhoneNumber());
        assertEquals("Barcelona", resultado.getFirst().getAddres());
        assertEquals(2, resultado.size());


        assertEquals(id2, resultado.getLast().getId());
        assertEquals("Anuel", resultado.getLast().getName());
        assertEquals(304753983, resultado.getLast().getPhoneNumber());
        assertEquals("Puerto Rico", resultado.getLast().getAddres());


    }

    @Test
    void debeEliminarUnClientExitosamente(){

        UUID id = UUID.randomUUID();

        clientUseCase.deleteClient(id);

        verify(clientRepositoryOutPort).deleteClientById(id);
    }
}
