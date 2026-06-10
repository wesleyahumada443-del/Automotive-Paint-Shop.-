package gm.Automotive.Paint.Shop.domain.ports.out;

import gm.Automotive.Paint.Shop.domain.model.Work;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WorkRepositoryOutPort {
    List<Work> listWorks();
    Work saveWork(Work work);
    Optional<Work> findById(UUID id);
    void deleteWorkById(UUID id);
}
