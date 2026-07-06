package gm.Automotive.Paint.Shop;

import gm.Automotive.Paint.Shop.aplication.WorkUseCase;
import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.domain.ports.out.WorkRepositoryOutPort;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class WorkUseCaseTest {

    @Mock
    WorkRepositoryOutPort workRepositoryOutPort;

    @InjectMocks
    WorkUseCase workUseCase;

    @Test
    void debeCrearUnTrabajoExitosamente(){

        var IdVehicle = UUID.randomUUID();

        LocalDate date = LocalDate.now();

        var Id = UUID.randomUUID();

        var work = new Work();

        work.setIdVehicle(IdVehicle);
        work.setId(Id);
        work.setDescription("Pintura");
        work.setPrice(new BigDecimal("5.000"));
        work.setDate(date);

        when(workRepositoryOutPort.saveWork(work))
                .thenReturn(work);

        workUseCase.createWork(work);

        ArgumentCaptor<Work> captor = ArgumentCaptor.forClass(Work.class);

        verify(workRepositoryOutPort).saveWork(captor.capture());

        Work workValue = captor.getValue();

        log.info("ctfjgchfhmgdmnb");
        assertEquals(Id, workValue.getId());
        assertEquals(IdVehicle, workValue.getIdVehicle());
        assertEquals("Pintura", workValue.getDescription());
        assertEquals(new BigDecimal("5.000"), workValue.getPrice());
        assertEquals(date, workValue.getDate());

        //verify(workRepositoryOutPort.saveWork(work));
    }

    @Test
    void debeBuscarUnTrabajoPorIdExitosamente(){

        UUID idWork = UUID.randomUUID();
        UUID idVehicle = UUID.randomUUID();

        LocalDate date = LocalDate.now();

        var work = new Work();

        work.setId(idWork);
        work.setIdVehicle(idVehicle);
        work.setDescription("Latoneria y Pintura");
        work.setDate(date);
        work.setPrice(new BigDecimal("5.000000"));

        when(workRepositoryOutPort.findById(idWork)).
                thenReturn(Optional.of(work));

       Work resultado = workUseCase.findWorkById(idWork);


        assertEquals(idWork, resultado.getId());
        assertEquals(idVehicle, resultado.getIdVehicle());
        assertEquals("Latoneria y Pintura", resultado.getDescription());
        assertEquals(date, resultado.getDate());
        assertEquals(new BigDecimal("5.000000"), resultado.getPrice());

        verify(workRepositoryOutPort).findById(idWork);

    }

    @Test
    void debeListarTodosLosTrabajosExistentesExitosamente() {
        UUID id1 = UUID.randomUUID();
        UUID idVehicle = UUID.randomUUID();
        UUID id2 = UUID.randomUUID();
        UUID idVehicle2 = UUID.randomUUID();

        var work1 = Work.builder().
                id(id1).
                description("Rines").
                price(new BigDecimal("300.000")).
                date(LocalDate.now()).
                idVehicle(idVehicle).
                build();

        var work2 = Work.builder().
                id(id2).
                description("Pulitura").
                price(new BigDecimal("350.000")).
                date(LocalDate.now()).
                idVehicle(idVehicle2).
                build();

        var list = List.of(work1, work2);

        when(workRepositoryOutPort.listWorks()).thenReturn(list);

        List<Work> resultado = workUseCase.listWorks();

        assertEquals(id1, resultado.getFirst().getId());
        assertEquals("Rines", resultado.getFirst().getDescription());
        assertEquals(new  BigDecimal("300.000"), resultado.getFirst().getPrice());
        assertEquals(LocalDate.now(), resultado.getFirst().getDate());
        assertEquals(idVehicle, resultado.getFirst().getIdVehicle());
        assertEquals(2,resultado.size());


        assertEquals(id2, resultado.getLast().getId());
        assertEquals("Pulitura", resultado.getLast().getDescription());
        assertEquals(new  BigDecimal("350.000"), resultado.getLast().getPrice());
        assertEquals(LocalDate.now(), resultado.getLast().getDate());
        assertEquals(idVehicle2, resultado.getLast().getIdVehicle());



        verify(workRepositoryOutPort).listWorks();




    }

    @Test
    void debeEliminarUnTrabajo(){

       UUID id = UUID.randomUUID();

       workUseCase.deleteWork(id);

        verify(workRepositoryOutPort).deleteWorkById(id);
    }
}