package com.cognizant.ProgramAndTraining.controller;

import com.cognizant.ProgramAndTraining.dto.TrainingDto;
import com.cognizant.ProgramAndTraining.projection.TrainingProjection;
import com.cognizant.ProgramAndTraining.service.ITrainingService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/training")
@Slf4j
public class TrainingController {

    private final ITrainingService trainingService;

    public TrainingController(ITrainingService trainingService) {
        this.trainingService = trainingService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TrainingProjection enrollUser(
            @Valid @RequestBody TrainingDto trainingDto) {

        log.info("POST /trainings – Enrolling user {} into program {}",
                trainingDto.getUserId(), trainingDto.getProgramId());

        return trainingService.enrollUser(trainingDto);
    }

    @GetMapping("/program/{programId}")
    public List<TrainingProjection> getTrainingsByProgram(
            @PathVariable Long programId) {

        log.info("GET /trainings/program/{}", programId);
        return trainingService.getTrainingsByProgram(programId);
    }

    @GetMapping("/user/{userId}")
    public List<TrainingProjection> getUserTrainings(
            @PathVariable Long userId) {

        log.info("GET /trainings/user/{}", userId);
        return trainingService.getUserTrainings(userId);
    }

    @PutMapping("/{trainingId}")
    public TrainingProjection updateTraining(
            @PathVariable Long trainingId,
            @RequestBody TrainingDto trainingDto) {

        log.info("PUT /trainings/{} – Updating training", trainingId);
        return trainingService.updateTraining(trainingId, trainingDto);
    }
}