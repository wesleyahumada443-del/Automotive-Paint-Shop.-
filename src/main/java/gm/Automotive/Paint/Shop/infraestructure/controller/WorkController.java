package gm.Automotive.Paint.Shop.infraestructure.controller;

import gm.Automotive.Paint.Shop.domain.model.Work;
import gm.Automotive.Paint.Shop.domain.ports.in.WorkUseCaseInPort;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.request.WorkRequest;
import gm.Automotive.Paint.Shop.infraestructure.persistence.dto.response.WorkResponse;
import gm.Automotive.Paint.Shop.infraestructure.persistence.mapper.WorkMapper;
import lombok.AllArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;



@Log4j2
@RequestMapping(value = "/works")
@RestController
@AllArgsConstructor
public class WorkController {

    private final WorkUseCaseInPort workUseCaseInPort;
    private final WorkMapper workMapper;


    @PostMapping
    public ResponseEntity<WorkResponse> createWork(@RequestBody @Validated WorkRequest workRequest){
        log.info("Your job is being created, please wait.");
        Work work = workMapper.toDomain(workRequest);

        Work workCreated = workUseCaseInPort.createWork(work);

        WorkResponse workResponse = workMapper.toResponse(workCreated);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(workResponse);
    }

    @GetMapping("/list")
    public ResponseEntity<List<WorkResponse>> listWorks(){
        log.info("Listing the jobs, please wait a moment.");

        List<Work> work = workUseCaseInPort.listWorks();

        List<WorkResponse> workResponse = work.stream().map(workMapper::toResponse).toList();
        return ResponseEntity.ok(workResponse);
    }

    @GetMapping("/{id}")
    public ResponseEntity<WorkResponse> findWorkById(@PathVariable UUID id){
        log.info("Looking for a job, please wait");

        Work work = workUseCaseInPort.findWorkById(id);

        WorkResponse workResponse = workMapper.toResponse(work);
        return ResponseEntity.ok(workResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteWorks(@PathVariable("id") UUID id){
        log.info("Job deleted, please wait a moment");
        workUseCaseInPort.deleteWork(id);
        return ResponseEntity.noContent().build();
    }
}
