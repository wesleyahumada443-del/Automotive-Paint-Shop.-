package gm.Automotive.Paint.Shop.infraestructure.controller;

import gm.Automotive.Paint.Shop.domain.model.Client;
import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.domain.ports.in.WorkUseCaseInPort;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;



@Log4j2
@RequestMapping(value = "/works")
@RestController
@AllArgsConstructor
public class WorkController {

    private final WorkUseCaseInPort workUseCaseInPort;


    @PostMapping
    public ResponseEntity<Work> createWork(@RequestBody Work work){
        log.info("Your job is being created, please wait.");
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workUseCaseInPort.createWork(work));
    }

    @GetMapping("/list")
    public ResponseEntity<List<Work>> listWorks(){
        log.info("Listing the jobs, please wait a moment.");
        return ResponseEntity.ok(workUseCaseInPort.listWorks());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Work> findWorkById(@PathVariable UUID id){
        log.info("Looking for a job, please wait");
        return ResponseEntity.ok(workUseCaseInPort.findWorkById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorks(@PathVariable("id") UUID id){
        log.info("Job deleted, please wait a moment");
        workUseCaseInPort.deleteWork(id);
        return ResponseEntity.noContent().build();
    }
}
