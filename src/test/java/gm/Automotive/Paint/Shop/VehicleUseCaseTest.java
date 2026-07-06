package gm.Automotive.Paint.Shop;

import gm.Automotive.Paint.Shop.aplication.VehicleUseCase;
import gm.Automotive.Paint.Shop.domain.model.Vehicle;
import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.domain.ports.out.VehicleRepositoryOutPort;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@Slf4j
@ExtendWith(MockitoExtension.class)
public class VehicleUseCaseTest {

    @Mock
    VehicleRepositoryOutPort vehicleRepositoryOutPort;

    @InjectMocks
     VehicleUseCase vehicleUseCase;

    @Test
    void debeCrearUnVehiculoExitosamente(){

        UUID idVehiculo = UUID.randomUUID();

        UUID idClient = UUID.randomUUID();

        var list = List.of(new Work(), new Work());

        var vehicle = new Vehicle();
        vehicle.setCarPlate("222222");
        vehicle.setWork(list);
        vehicle.setModel("Chevrolet");
        vehicle.setColor("Blanco");
        vehicle.setIdClient(idClient);
        vehicle.setId(idVehiculo);

        when(vehicleRepositoryOutPort.saveVehicle(any()))
                .thenReturn(vehicle);

         vehicleUseCase.createVehicle(vehicle);

         ArgumentCaptor<Vehicle> captor = ArgumentCaptor.forClass(Vehicle.class);

         verify(vehicleRepositoryOutPort).saveVehicle(captor.capture());

         var veicleValue = captor.getValue();

         log.info(veicleValue.getModel());
        assertEquals("222222", veicleValue.getCarPlate());
        assertEquals("Chevrolet", veicleValue.getModel());
        assertEquals("Blanco", veicleValue.getColor());
//        assertEquals(2, veicleValue.getWork().size());

        verify(vehicleRepositoryOutPort).saveVehicle(any());

    }

    @Test
    void debeBuscarUnVehiculoPorIdExitosamente(){

        UUID idVehiculo = UUID.randomUUID();

        UUID idClient = UUID.randomUUID();

        var list = List.of(new Work());

        var vehiculo = new Vehicle();
        vehiculo.setId(idVehiculo);
        vehiculo.setIdClient(idClient);
        vehiculo.setModel("Volkswagen");
        vehiculo.setColor("Plata");
        vehiculo.setWork(list);
        vehiculo.setCarPlate("AR852Q");

        when(vehicleRepositoryOutPort.findById(idVehiculo))
                .thenReturn(vehiculo);


        Vehicle resultado = vehicleUseCase.findVehicle(idVehiculo);

        assertEquals(idVehiculo, resultado.getId());
        assertEquals(idClient, resultado.getIdClient());
        assertEquals("Volkswagen", resultado.getModel());
        assertEquals("Plata", resultado.getColor());
        assertEquals(list, resultado.getWork());
        assertEquals("AR852Q", resultado.getCarPlate());

        verify(vehicleRepositoryOutPort).findById(idVehiculo);
    }


    @Test
    void debeListarTodosLosVehiculosExistentesExitosamente(){

        UUID idVehicle = UUID.randomUUID();
        UUID idVehicle2 = UUID.randomUUID();

        UUID idClient = UUID.randomUUID();
        UUID idClient2 = UUID.randomUUID();

        var vehicle1 = Vehicle.builder()
                .id(idVehicle)
                .model("Toyota")
                .carPlate("AZ84R9")
                .color("Blanco")
                .idClient(idClient)
                .work(List.of())
                .build();

        var vehicle2 = Vehicle.builder()
                .id(idVehicle2)
                .model("Lexus")
                .carPlate("GD89R5")
                .color("Azul Perlado")
                .idClient(idClient2)
                .work(List.of())
                .build();

        var list = List.of(vehicle1, vehicle2);

        when(vehicleRepositoryOutPort.listVehicles()).thenReturn(list);

        List<Vehicle> resultado = vehicleUseCase.listVehicles();

        assertEquals(idVehicle, resultado.getFirst().getId());
        assertEquals("Toyota", resultado.getFirst().getModel());
        assertEquals("AZ84R9", resultado.getFirst().getCarPlate());
        assertEquals("Blanco", resultado.getFirst().getColor());
        assertEquals(idClient, resultado.getFirst().getIdClient());
        assertEquals(2, resultado.size());


        assertEquals(idVehicle2, resultado.getLast().getId());
        assertEquals("Lexus", resultado.getLast().getModel());
        assertEquals("GD89R5", resultado.getLast().getCarPlate());
        assertEquals("Azul Perlado", resultado.getLast().getColor());
        assertEquals(idClient2, resultado.getLast().getIdClient());

        verify(vehicleRepositoryOutPort).listVehicles();

    }


    @Test
    void debeEliminarUnVehiculoExitosamente(){

        UUID id = UUID.randomUUID();

        vehicleUseCase.deleteVehicle(id);

        verify(vehicleRepositoryOutPort).deleteVehicle(id);
    }

}
