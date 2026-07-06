package gm.Automotive.Paint.Shop.infraestructure.controller;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.domain.ports.in.ClientUseCaseInPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.ClientRequest;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response.ClientResponse;
import gm.Automotive.Paint.Shop.infraestructure.persistence.mapper.ClientMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;


@AllArgsConstructor
@Log4j2
@RequestMapping(value = "/client")
@RestController
public class ClientController {

    private final ClientUseCaseInPort clientUseCaseInPort;
    private final ClientMapper clientMapper;


    @Operation(
            summary = "Crear Cliente",
            description = "Se Registra un nuevo Cliente en el Sistema."
    )

    @ApiResponse(
            responseCode = "201",
            description = "Se ha registrado de manera exitosa el Cliente"
    )

    @PostMapping
    public ResponseEntity<ClientResponse> createClient(@RequestBody @Validated ClientRequest clientRequest){ //todo crear request y validar cada campo en caso sea abligatorio(el campo)
        log.info("Your Client is being created, please wait.");
        Client client = clientMapper.toDomain(clientRequest);

        Client clientCreated  = clientUseCaseInPort.createClient(client);

        ClientResponse clientResponse = clientMapper.toResponse(clientCreated);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clientResponse); // TODO MAP PATA INPUT
    }

    @Operation(
            summary = "Listar Clientes",
            description = "Se listan los CLientes existentes."
    )

    @ApiResponse(
            responseCode = "200",
            description = "Como resultado se devuelven los Clientes encontrados."
    )

    @GetMapping("/list")
    public ResponseEntity<List<ClientResponse>> listClients(){
        log.info("List of clients, please, wait a moment");

        List<Client> clients = clientUseCaseInPort.listClient();

        List<ClientResponse> clientResponse = clients.stream().map(clientMapper::toResponse).toList();

        return ResponseEntity.ok(clientResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteClient(@PathVariable UUID id){
        clientUseCaseInPort.deleteClient(id);
        return ResponseEntity.noContent().build();

    }

    @Operation(
            summary = "Buscar un Cliente por su ID",
            description = "Obtiene la información de un cliente registrado en el sistema mediante su identificador único"
    )

    @ApiResponse(
            responseCode = "200",
            description = "Cliente encontrado correctamente"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Cliente no encontrado con el ID proporcionado."
    )
    @GetMapping("/{id}")
    public ResponseEntity<ClientResponse> findByClientId(@PathVariable UUID id){
        log.info("Looking for the client");

        Client client = clientUseCaseInPort.findByClientId(id);

        ClientResponse clientResponse = clientMapper.toResponse(client);

        return ResponseEntity.ok(clientResponse);
    }

}
