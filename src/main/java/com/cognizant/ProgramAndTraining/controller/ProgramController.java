package com.cognizant.ProgramAndTraining.controller;

import com.cognizant.ProgramAndTraining.dto.ProgramDto;
import com.cognizant.ProgramAndTraining.projection.ProgramProjection;
import com.cognizant.ProgramAndTraining.service.IProgramService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/programs")
@Slf4j
public class ProgramController {

    private final IProgramService programService;

    public ProgramController(IProgramService programService) {
        this.programService = programService;
    }

    @GetMapping
    public List<ProgramProjection> getAllPrograms() {
        log.info("GET /programs – Fetching all programs");
        return programService.getAllPrograms();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProgramProjection createProgram(
            @Valid @RequestBody ProgramDto programDto) {

        log.info("POST /programs – Creating program: {}", programDto.getTitle());
        return programService.createProgram(programDto);
    }

    @GetMapping("/{programId}")
    public ProgramProjection getProgram(@PathVariable Long programId) {
        log.info("GET /programs/{} – Fetching program", programId);
        return programService.getProgram(programId);
    }

    @PutMapping("/{programId}")
    public ProgramProjection updateProgram(
            @PathVariable Long programId,
            @RequestBody ProgramDto programDto) {

        log.info("PUT /programs/{} – Updating program", programId);
        return programService.updateProgram(programId, programDto);
    }
}
