package gm.Automotive.Paint.Shop.infraestructure.persistence.repository;

import gm.Automotive.Paint.Shop.infraestructure.entities.VehicleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface VehicleRepositoryJpa extends JpaRepository<VehicleEntity, UUID> {

    boolean existsByCarPlate(String carplate);
}
