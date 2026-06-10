package gm.Automotive.Paint.Shop.aplication;

import gm.Automotive.Paint.Shop.domain.exceptions.VehicleException;
import gm.Automotive.Paint.Shop.domain.exceptions.WorkException;
import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.domain.ports.in.WorkUseCaseInPort;
import gm.Automotive.Paint.Shop.domain.ports.out.WorkRepositoryOutPort;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;


/**
 * This class is responsible for the implement de business logic.
 *
 * @author Wesley Ahumada
 */

@Slf4j
@Component
@Service
@AllArgsConstructor
public class WorkUseCase  implements WorkUseCaseInPort {

    private final WorkRepositoryOutPort workRepositoryOutPort;

    @Override
    public Work createWork(Work work) {

        if(work == null){
            throw new VehicleException("La descripcion del trabajo a realizar no pueder ser nula, por favor ingrese los datos correspondientes.");
        }

        var work1 = new Work();

        work1.setDate(work.getDate());
        work1.setDescription(work.getDescription());
        work1.setPrice(work.getPrice());
        work1.setIdVehicle(work.getIdVehicle());

        return workRepositoryOutPort.saveWork(work1);
    }

    @Override
    public Work findWorkById(UUID id) {
        log.info("Looking for a job, please wait");
        return workRepositoryOutPort.findById(id).orElseThrow(() -> new WorkException("Work not found")) ;
    }

    @Override
    public void deleteWork(UUID id) {

        if (id == null ){
            throw new VehicleException("The Id Work cannot be null");
        }
        log.info("The job is being deleted, please wait.");
        workRepositoryOutPort.deleteWorkById(id);

    }
    @Override
    public List<Work> listWorks() {
        log.info("The jobs are being listed, please wait.");
        return workRepositoryOutPort.listWorks();
    }
}
