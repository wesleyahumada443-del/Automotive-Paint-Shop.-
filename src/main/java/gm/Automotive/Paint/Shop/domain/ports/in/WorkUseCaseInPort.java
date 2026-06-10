package gm.Automotive.Paint.Shop.domain.ports.in;

import gm.Automotive.Paint.Shop.domain.model.Work;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface WorkUseCaseInPort {
    Work createWork(Work work);

    Work findWorkById(UUID id);

    void deleteWork(UUID id);

    List<Work> listWorks();
}
