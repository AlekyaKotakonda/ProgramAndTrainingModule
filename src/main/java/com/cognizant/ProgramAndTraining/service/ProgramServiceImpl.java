package com.cognizant.ProgramAndTraining.service;

import com.cognizant.ProgramAndTraining.dto.ProgramDto;
import com.cognizant.ProgramAndTraining.entity.Program;
import com.cognizant.ProgramAndTraining.projection.ProgramProjection;
import com.cognizant.ProgramAndTraining.repository.ProgramRepository;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ProgramServiceImpl implements IProgramService {

    private final ProgramRepository programRepository;

    public ProgramServiceImpl(ProgramRepository programRepository) {
        this.programRepository = programRepository;
    }

    @Transactional
    public ProgramProjection createProgram(ProgramDto dto) {

        Program program = new Program();
        program.setTitle(dto.getTitle());
        program.setDescription(dto.getDescription());
        program.setStartDate(dto.getStartDate());
        program.setEndDate(dto.getEndDate());
        program.setStatus(dto.getStatus() != null ? dto.getStatus() : "ACTIVE");

        Program saved = programRepository.save(program);
        return mapToProjection(saved);
    }

    public List<ProgramProjection> getAllPrograms() {
        return programRepository.findAllPrograms();
    }

    public ProgramProjection getProgram(Long programId) {
        Program program = programRepository.findById(programId)
                .orElseThrow(() -> new com.cognizant.ProgramAndTraining.exception.ProgramException("Program not found"));
        return mapToProjection(program);
    }

    @Transactional
    public ProgramProjection updateProgram(Long programId, ProgramDto dto) {

        Program program = programRepository.findById(programId)
                .orElseThrow(() -> new com.cognizant.ProgramAndTraining.exception.ProgramException("Program not found"));

        if (dto.getTitle() != null) program.setTitle(dto.getTitle());
        if (dto.getDescription() != null) program.setDescription(dto.getDescription());
        if (dto.getStartDate() != null) program.setStartDate(dto.getStartDate());
        if (dto.getEndDate() != null) program.setEndDate(dto.getEndDate());
        if (dto.getStatus() != null) program.setStatus(dto.getStatus());

        return mapToProjection(programRepository.save(program));
    }

    private ProgramProjection mapToProjection(Program p) {
        return new ProgramProjection(
                p.getProgramId(),
                p.getTitle(),
                p.getDescription(),
                p.getStartDate(),
                p.getEndDate(),
                p.getStatus()
        );
    }
}