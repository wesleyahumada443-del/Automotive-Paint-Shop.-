package gm.Automotive.Paint.Shop.infraestructure.controller;

import gm.Automotive.Paint.Shop.domain.model.Vehicle;
import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.domain.ports.in.VehicleUseCaseInPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.VehicleRequest;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response.VehicleResponse;
import gm.Automotive.Paint.Shop.infraestructure.persistence.mapper.VehicleMapper;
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

@RequestMapping(value = "/vehicle")
@RestController
@Log4j2
@AllArgsConstructor
public class VehicleController {

    private final VehicleUseCaseInPort vehicleUseCaseInPort;
    private final VehicleMapper vehicleMapper;


    @Operation(
            summary = "Crear Vehiculo",
            description = "Se Registra un nuevo vehiculo en el Sistema."
    )

    @ApiResponse(
            responseCode = "201",
            description = "El Vehiculo ha sido creado existosamente."
    )

    @PostMapping
    public ResponseEntity<VehicleResponse> createVehicle(@RequestBody @Validated VehicleRequest vehicleRequest){
        log.info("Your job is being created, please wait.");
         Vehicle vehicle = vehicleMapper.toDomain(vehicleRequest);

        Vehicle vehicleCreated = vehicleUseCaseInPort.createVehicle(vehicle);

         VehicleResponse vehicleResponse = vehicleMapper.toResponse(vehicleCreated);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(vehicleResponse);
    }

    @Operation(
            summary = "Listar vehiculos",
            description = "Busca una lista de vehiculos."
    )
    @ApiResponse(
            responseCode = "200",
            description = "Traer como respuesta una lista de vehiculos."
    )
    @GetMapping
    public ResponseEntity<List<VehicleResponse>> listVehicle(){
        log.info("Listing of vehicles");

        List<Vehicle> vehicle = vehicleUseCaseInPort.listVehicles();

        List<VehicleResponse> vehicleResponse = vehicle.stream().map(vehicleMapper::toResponse).toList();
        return ResponseEntity.ok(vehicleResponse);
    }


    @GetMapping("/{id}")
    public VehicleResponse findVehicle(@PathVariable UUID id){
        log.info("Looking for your vehicle, please wait.");

         Vehicle vehicle = vehicleUseCaseInPort.findVehicle(id);

         VehicleResponse vehicleResponse = vehicleMapper.toResponse(vehicle);
        return vehicleResponse;
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteVehicle(@PathVariable UUID id){
        vehicleUseCaseInPort.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
}
