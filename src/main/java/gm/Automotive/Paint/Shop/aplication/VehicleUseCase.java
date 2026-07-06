package gm.Automotive.Paint.Shop.aplication;

import gm.Automotive.Paint.Shop.domain.exceptions.VehicleException;
import gm.Automotive.Paint.Shop.domain.model.Vehicle;
import gm.Automotive.Paint.Shop.domain.ports.in.VehicleUseCaseInPort;
import gm.Automotive.Paint.Shop.domain.ports.out.VehicleRepositoryOutPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.VehicleRequest;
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

public class VehicleUseCase  implements VehicleUseCaseInPort {

    private final VehicleRepositoryOutPort vehicleRepositoryOutPort;

    @Override
    public Vehicle createVehicle(Vehicle vehicle) {

        if (vehicle == null) {
            throw new VehicleException("Vehicle cannot be null.");
        }


        if (vehicle.getModel() == null || vehicle.getModel().isBlank()) {
            throw new VehicleException("The vehicle model must be specified.");
        }

        if (vehicle.getCarPlate() == null || vehicle.getCarPlate().isBlank()) {  //todo validar formatro de la placa crea metodo
            throw new VehicleException("The vehicle license plate must be specified.");
        }

        String carPlate = vehicle.getCarPlate().trim().toUpperCase();

        if (vehicleRepositoryOutPort.existByCarPlate(carPlate)) {
            throw new VehicleException("The vehicle already exist.");
        }

        if (carPlate.length() != 6) {
            throw new VehicleException("The vehicle license plate must contain 6 characters.");
        }

        if (vehicle.getColor() == null || vehicle.getColor().isBlank()) {
            throw new VehicleException("The color of the vehicle must be specified.");
        }

        /*vehicle.setCarPlate(carPlate);

        var ve = new Vehicle();

        ve.setColor(vehicle.getColor());
        ve.setCarPlate(carPlate);
        ve.setModel(vehicle.getModel());
        ve.setIdClient(vehicle.getIdClient());*/


        Vehicle vehiclet = new Vehicle();
        vehiclet.setColor(vehicle.getColor());
        vehiclet.setModel(vehicle.getModel());
        vehiclet.setCarPlate(vehicle.getCarPlate());

        if(vehicleRepositoryOutPort.existByCarPlate(vehicle.getCarPlate())){
            throw new VehicleException("The vehicle already exist");
        }

        log.info("Creating vehicle with plate {}", carPlate);
        return vehicleRepositoryOutPort.saveVehicle(vehiclet);
    }

    @Override
    public void deleteVehicle(UUID id) {
        if(id == null ){
            throw new VehicleException("Vehicle cannot be null");
        }
        log.info("Deleting vehicle with id {}", id);
        vehicleRepositoryOutPort.deleteVehicle(id);

    }
    @Override
    public Vehicle findVehicle(UUID id) {

        if(id == null){
            throw new VehicleException("The Id the vehicle cannot be null");
        }
        return vehicleRepositoryOutPort.findById(id);
    }

    @Override
    public List<Vehicle> listVehicles() {
        log.info("Listing all vehicles, please wait a moment.");
        return vehicleRepositoryOutPort.listVehicles();
    }
}

