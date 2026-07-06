package gm.Automotive.Paint.Shop.infraestructure.adapter;

import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.domain.ports.out.WorkRepositoryOutPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.mapper.WorkMapper;
import gm.Automotive.Paint.Shop.infraestructure.persistence.repository.WorkRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public class WorkRepositoryAdapter implements WorkRepositoryOutPort {


    private final WorkRepository workRepositoryJpa; // todo quitar jpa
    private final WorkMapper workMapper;


    public WorkRepositoryAdapter(WorkRepository workRepositoryJpa, WorkMapper workMapper ) {
        this.workRepositoryJpa = workRepositoryJpa;
        this.workMapper = workMapper;

    }

    @Override
    public List<Work> listWorks() {
        return workRepositoryJpa
                .findAll()
                .stream()
                .map(workMapper::toDomain)
                .toList();
    }


   // @Override
    public Work saveWork(Work work) {
        var workEntity = workRepositoryJpa.save(workMapper.toEntity(work)
        );
        return workMapper.toDomain(workEntity);
    }

    @Override
    public Optional<Work> findById(UUID id) {
        return workRepositoryJpa.findById(id)
                .map(workMapper::toDomain);
    }

    @Override
    public void deleteWorkById(UUID id) {
        workRepositoryJpa.deleteById(id);

    }
}
