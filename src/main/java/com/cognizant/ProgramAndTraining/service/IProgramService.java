package com.cognizant.ProgramAndTraining.service;

import com.cognizant.ProgramAndTraining.dto.ProgramDto;
import com.cognizant.ProgramAndTraining.projection.ProgramProjection;

import java.util.List;

public interface IProgramService {

    ProgramProjection createProgram(ProgramDto programDto);

    List<ProgramProjection> getAllPrograms();

    ProgramProjection updateProgram(Long programId, ProgramDto programDto);

    ProgramProjection getProgram(Long programId);
}
