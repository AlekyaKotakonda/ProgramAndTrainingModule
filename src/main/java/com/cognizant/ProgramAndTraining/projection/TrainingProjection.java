package com.cognizant.ProgramAndTraining.projection;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDate;

@AllArgsConstructor
@Getter
public class TrainingProjection {

    private Long trainingId;
    private Long programId;
    private Long userId;
    private LocalDate completionDate;
    private String status;
}