package gm.Automotive.Paint.Shop.infraestructure.persistence.mapper;

import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.WorkRequest;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response.WorkResponse;
import gm.Automotive.Paint.Shop.infraestructure.persistence.entities.VehicleEntity;
import gm.Automotive.Paint.Shop.infraestructure.persistence.entities.WorkEntity;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class WorkMapper {


    public Work toDomain (WorkEntity workEntity){


     return Work.builder().
             id(workEntity.getId())
             .description(workEntity.getDescription())
             .price(workEntity.getPrice()).
             date(workEntity.getDate()).
             idVehicle(workEntity.getVehicle() != null ? workEntity.getVehicle().getId() : null)
             .build();
    }

    public WorkEntity toEntity (Work work){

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

    public Work toDomain(WorkRequest workRequest) {
        return Work.builder()
                .description(workRequest.getDescription())
                .date(workRequest.getDate())
                .price(workRequest.getPrice())
                .id(workRequest.getIdVehicle())
                .build();
    }

    public WorkResponse toResponse(Work work){
        WorkResponse workResponse = new WorkResponse();

        workResponse.setIdWork(work.getId());
        workResponse.setDescription(work.getDescription());
        workResponse.setPrice(work.getPrice());
        workResponse.setDate(work.getDate());
        workResponse.setIdVehicle(work.getIdVehicle());

        return workResponse;
    }


    public List<Work> toDomainList(List<WorkEntity> entityList){

        return entityList.stream().map(this::toDomain).toList();

    }


    public  List<WorkEntity> toEntityList(List<Work> domainList){

        var list = domainList.stream().map(this::toEntity).toList();

        return list;
    }
}
