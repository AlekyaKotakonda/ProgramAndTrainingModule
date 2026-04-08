package com.cognizant.ProgramAndTraining.service;


import com.cognizant.ProgramAndTraining.dto.TrainingDto;
import com.cognizant.ProgramAndTraining.entity.Program;
import com.cognizant.ProgramAndTraining.entity.Training;
import com.cognizant.ProgramAndTraining.exception.ProgramException;
import com.cognizant.ProgramAndTraining.exception.TrainingException;
import com.cognizant.ProgramAndTraining.projection.TrainingProjection;
import com.cognizant.ProgramAndTraining.repository.ProgramRepository;
import com.cognizant.ProgramAndTraining.repository.TrainingRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@Slf4j
public class TrainingServiceImpl implements ITrainingService {

    private final TrainingRepository trainingRepository;
    private final ProgramRepository programRepository;

    public TrainingServiceImpl(TrainingRepository trainingRepository,
                               ProgramRepository programRepository) {
        this.trainingRepository = trainingRepository;
        this.programRepository = programRepository;
    }

    @Transactional
    public TrainingProjection enrollUser(TrainingDto dto) {

        Program program = programRepository.findById(dto.getProgramId())
                .orElseThrow(() -> new ProgramException("Program not found"));

        Training training = new Training();
        training.setProgram(program);
        training.setUserId(dto.getUserId());
        training.setStatus(dto.getStatus() != null ? dto.getStatus() : "ENROLLED");
        training.setCompletionDate(dto.getCompletionDate());

        return mapToProjection(trainingRepository.save(training));
    }

    public List<TrainingProjection> getTrainingsByProgram(Long programId) {
        return trainingRepository.findByProgramId(programId);
    }

    public List<TrainingProjection> getUserTrainings(Long userId) {
        return trainingRepository.findByUserId(userId);
    }

    @Transactional
    public TrainingProjection updateTraining(Long trainingId, TrainingDto dto) {

        Training training = trainingRepository.findById(trainingId)
                .orElseThrow(() -> new TrainingException("Training not found"));

        if (dto.getStatus() != null) {
            training.setStatus(dto.getStatus());
            if ("COMPLETED".equalsIgnoreCase(dto.getStatus())
                    && training.getCompletionDate() == null) {
                training.setCompletionDate(LocalDate.now());
            }
        }

        if (dto.getCompletionDate() != null) {
            training.setCompletionDate(dto.getCompletionDate());
        }

        return mapToProjection(trainingRepository.save(training));
    }

    private TrainingProjection mapToProjection(Training t) {
        return new TrainingProjection(
                t.getTrainingId(),
                t.getProgram().getProgramId(),
                t.getUserId(),
                t.getCompletionDate(),
                t.getStatus()
        );
    }
}
