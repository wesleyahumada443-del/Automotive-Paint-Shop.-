package gm.Automotive.Paint.Shop.infraestructure.persistence.repository;

import gm.Automotive.Paint.Shop.infraestructure.persistence.entities.ClientEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ClientRepository extends JpaRepository<ClientEntity, UUID> {
}
