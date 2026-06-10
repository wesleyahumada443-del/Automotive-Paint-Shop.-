package gm.Automotive.Paint.Shop.domain.ports.in;

import gm.Automotive.Paint.Shop.domain.model.Vehicle;

import java.util.List;
import java.util.UUID;

public interface VehicleUseCaseInPort {
    Vehicle createVehicle(Vehicle vehicle);

    void deleteVehicle(UUID id);

    Vehicle findVehicle(UUID id);

    List<Vehicle> listVehicles();
}
