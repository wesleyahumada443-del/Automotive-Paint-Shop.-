package gm.Automotive.Paint.Shop.infraestructure.controller;

import gm.Automotive.Paint.Shop.domain.model.Vehicle;
import gm.Automotive.Paint.Shop.domain.ports.in.VehicleUseCaseInPort;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RequestMapping(value = "/vehicle")
@RestController
@Log4j2
@AllArgsConstructor
public class VehicleController {

    private final VehicleUseCaseInPort vehicleUseCaseInPort;
    @PostMapping
    public ResponseEntity<Vehicle> createVehicle(@RequestBody Vehicle vehicle){
        log.info("Your job is being created, please wait.");
        return ResponseEntity.status(HttpStatus.CREATED).body(vehicleUseCaseInPort.createVehicle(vehicle));
    }

    @GetMapping
    public ResponseEntity<List<Vehicle>> listVehicle(){
        log.info("Listing of vehicles");
        return ResponseEntity.ok(vehicleUseCaseInPort.listVehicles());
    }


    @GetMapping("/{id}")
    public Vehicle findVehicle(@PathVariable UUID id){
        log.info("Looking for your vehicle, please wait.");
        return vehicleUseCaseInPort.findVehicle(id);
    }

    @DeleteMapping
    public ResponseEntity<Void> deleteVehicle(@PathVariable UUID id){
        vehicleUseCaseInPort.deleteVehicle(id);
        return ResponseEntity.noContent().build();
    }
}
