package com.cognizant.ProgramAndTraining.service;


import com.cognizant.ProgramAndTraining.dto.TrainingDto;
import com.cognizant.ProgramAndTraining.projection.TrainingProjection;

import java.util.List;

public interface ITrainingService {

    TrainingProjection enrollUser(TrainingDto trainingDto);

    List<TrainingProjection> getTrainingsByProgram(Long programId);

    List<TrainingProjection> getUserTrainings(Long userId);

    TrainingProjection updateTraining(Long trainingId, TrainingDto trainingDto);
}
