package gm.Automotive.Paint.Shop.domain.ports.out;

import gm.Automotive.Paint.Shop.domain.model.Vehicle;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.VehicleRequest;

import java.util.List;
import java.util.UUID;

public interface VehicleRepositoryOutPort {

    List<Vehicle> listVehicles();
    Vehicle saveVehicle(Vehicle vehicle);
    void deleteVehicle(UUID id);
    boolean existByCarPlate(String carPlate);
    Vehicle findByVehicleId(UUID id);

    Vehicle findById(UUID id);
}
