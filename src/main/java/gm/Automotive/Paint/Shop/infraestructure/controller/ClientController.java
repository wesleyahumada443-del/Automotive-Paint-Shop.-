package gm.Automotive.Paint.Shop.infraestructure.controller;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.domain.ports.in.ClientUseCaseInPort;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@AllArgsConstructor
@Log4j2
@RequestMapping(value = "/client")
@RestController
public class ClientController {

    private final ClientUseCaseInPort clientUseCaseInPort;


    @PostMapping
    public ResponseEntity<Client> createClient(@RequestBody Client client){
        log.info("Your Client is being created, please wait.");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clientUseCaseInPort.createClient(client));
    }

    @GetMapping("/list")
    public ResponseEntity<List<Client>> listClients(){
        log.info("List of clients, please, wait a moment");
        return ResponseEntity.ok(clientUseCaseInPort.listClient());
    }

    @GetMapping("/{id}")
    public ResponseEntity <Client> findByClientId(@PathVariable UUID id){
        log.info("Looking for the client");
        return ResponseEntity.ok(clientUseCaseInPort.findByClientId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable UUID id){
        clientUseCaseInPort.deleteClient(id);
        return ResponseEntity.noContent().build();
    }

}
