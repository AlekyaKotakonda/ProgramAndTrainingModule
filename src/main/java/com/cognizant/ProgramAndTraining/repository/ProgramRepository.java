package com.cognizant.ProgramAndTraining.repository;

import com.cognizant.ProgramAndTraining.entity.Program;
import com.cognizant.ProgramAndTraining.projection.ProgramProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProgramRepository extends JpaRepository<Program, Long> {

    @Query("""
        SELECT new com.cognizant.ProgramAndTraining.projection.ProgramProjection(
            p.programId, p.title, p.description, p.startDate, p.endDate, p.status
        )
        FROM Program p
    """)
    List<ProgramProjection> findAllPrograms();
}