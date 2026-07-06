package gm.Automotive.Paint.Shop.infraestructure.adapter;

import gm.Automotive.Paint.Shop.domain.model.Vehicle;
import gm.Automotive.Paint.Shop.domain.ports.out.VehicleRepositoryOutPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.mapper.VehicleMapper;
import gm.Automotive.Paint.Shop.infraestructure.persistence.repository.VehicleRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public class VehicleRepositoryAdapter implements VehicleRepositoryOutPort {

    private final VehicleRepository vehicleRepositoryJpa;
    private final VehicleMapper vehicleMapper;

    public VehicleRepositoryAdapter(VehicleRepository vehicleRepositoryJpa, VehicleMapper vehicleMapper) {
        this.vehicleRepositoryJpa = vehicleRepositoryJpa;
        this.vehicleMapper = vehicleMapper;
    }

    @Override
    public List<Vehicle> listVehicles() {
        return vehicleRepositoryJpa.findAll()
                .stream()
                .map(vehicleMapper::toDomain)
                .toList();
    }

    @Override
    public Vehicle saveVehicle(Vehicle vehicle) {
        var vehicleEntity = vehicleRepositoryJpa.save(vehicleMapper.toEntity(vehicle));
        return vehicleMapper.toDomain(vehicleEntity);
    }
    @Override
    public void deleteVehicle(UUID id) {
        vehicleRepositoryJpa.deleteById(id);
    }

    @Override
    public boolean existByCarPlate(String carPlate) {
        return vehicleRepositoryJpa.existsByCarPlate(carPlate);
    }

    @Override
    public Vehicle findByVehicleId(UUID id) {
        return null;
    }

    @Override
    public Vehicle findById(UUID id) {
        return vehicleRepositoryJpa.findById(id)
                .map(vehicleMapper::toDomain)
                .orElse(null);
    }
}
