package com.cognizant.ProgramAndTraining.repository;

import com.cognizant.ProgramAndTraining.entity.Training;
import com.cognizant.ProgramAndTraining.projection.TrainingProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TrainingRepository extends JpaRepository<Training, Long> {

    @Query("""
        SELECT new com.cognizant.ProgramAndTraining.projection.TrainingProjection(
            t.trainingId, t.program.programId, t.userId, t.completionDate, t.status
        )
        FROM Training t
        WHERE t.program.programId = :programId
    """)
    List<TrainingProjection> findByProgramId(@Param("programId") Long programId);

    @Query("""
        SELECT new com.cognizant.ProgramAndTraining.projection.TrainingProjection(
            t.trainingId, t.program.programId, t.userId, t.completionDate, t.status
        )
        FROM Training t
        WHERE t.userId = :userId
    """)
    List<TrainingProjection> findByUserId(@Param("userId") Long userId);
}