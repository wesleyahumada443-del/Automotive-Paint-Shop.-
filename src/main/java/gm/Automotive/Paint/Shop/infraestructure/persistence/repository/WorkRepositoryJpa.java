package gm.Automotive.Paint.Shop.infraestructure.persistence.repository;

import gm.Automotive.Paint.Shop.infraestructure.entities.WorkEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface WorkRepositoryJpa extends JpaRepository<WorkEntity, UUID> {
}
