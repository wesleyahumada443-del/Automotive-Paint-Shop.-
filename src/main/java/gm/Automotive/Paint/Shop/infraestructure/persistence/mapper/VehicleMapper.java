package gm.Automotive.Paint.Shop.infraestructure.persistence.mapper;

import gm.Automotive.Paint.Shop.domain.model.Vehicle;
import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.VehicleRequest;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response.VehicleResponse;
import gm.Automotive.Paint.Shop.infraestructure.persistence.entities.ClientEntity;
import gm.Automotive.Paint.Shop.infraestructure.persistence.entities.VehicleEntity;
import gm.Automotive.Paint.Shop.infraestructure.persistence.entities.WorkEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class VehicleMapper {



    public Vehicle toDomain(VehicleEntity vehicleEntity){
        return Vehicle.builder().
                id(vehicleEntity.getId())
                .model(vehicleEntity.getModel())
                .carPlate(vehicleEntity.getCarPlate())
                .color(vehicleEntity.getColor())
                .idClient(vehicleEntity.getClient() != null ? vehicleEntity.getClient().getId() : null)
//                .work(toDomainList(vehicleEntity.getWorks()))
                .build();
    }

    public VehicleEntity toEntity(Vehicle vehicle){

        VehicleEntity vehicleEntity = new VehicleEntity();


        vehicleEntity.setId(vehicle.getId());
        vehicleEntity.setModel(vehicle.getModel());
        vehicleEntity.setCarPlate(vehicle.getCarPlate());
        vehicleEntity.setColor(vehicle.getColor());
//        vehicleEntity.setWorks(toEntityList(vehicle.getWork()));

        if (vehicle.getIdClient() != null){
            var client = new ClientEntity();
            client.setId(vehicle.getIdClient());
            vehicleEntity.setClient(client);
        }

        return vehicleEntity;
    }


    public Vehicle toDomain(VehicleRequest vehicleRequest){
        return  Vehicle.builder()
                        .model(vehicleRequest.getModel())
                        .carPlate(vehicleRequest.getCarPlate())
                        .color(vehicleRequest.getColor())
                        .id(vehicleRequest.getId())
                        .build();
    }

    public VehicleResponse toResponse(Vehicle vehicle){
        VehicleResponse vehicleResponse = new VehicleResponse();

        vehicleResponse.setIdVehicle(vehicle.getId());
        vehicleResponse.setModel(vehicle.getModel());
        vehicleResponse.setColor(vehicle.getColor());
        vehicleResponse.setCarPlate(vehicle.getCarPlate());

        return vehicleResponse;
    }

    private Work toDomain (WorkEntity workEntity){


        return Work.builder().
                id(workEntity.getId())
                .description(workEntity.getDescription())
                .price(workEntity.getPrice()).
                date(workEntity.getDate()).
                idVehicle(workEntity.getVehicle() != null ? workEntity.getVehicle().getId() : null)
                .build();
    }

    private WorkEntity toEntity (Work work){

        WorkEntity work1 = new WorkEntity();


        work1.setId(work.getId());
        work1.setDescription(work.getDescription());
        work1.setPrice(work.getPrice());
        work1.setDate(work.getDate());

        if (work.getIdVehicle() != null) {
            var vehicle = new VehicleEntity();
            vehicle.setId(work.getIdVehicle());
            work1.setVehicle(vehicle);
        }
        return work1;
    }


    private List<Work> toDomainList(List<WorkEntity> entityList){

        return entityList.stream().map(this::toDomain).toList();

    }


    private   List<WorkEntity> toEntityList(List<Work> domainList){

        return domainList.stream().map(this::toEntity).toList();

    }
}
