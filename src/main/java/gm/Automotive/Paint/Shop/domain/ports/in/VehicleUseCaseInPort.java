package gm.Automotive.Paint.Shop.domain.ports.in;

import gm.Automotive.Paint.Shop.domain.model.Vehicle;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.VehicleRequest;

import java.util.List;
import java.util.UUID;

public interface VehicleUseCaseInPort {
    Vehicle createVehicle(Vehicle vehicle);

    void deleteVehicle(UUID id);

    Vehicle findVehicle(UUID id);

    List<Vehicle> listVehicles();
}
