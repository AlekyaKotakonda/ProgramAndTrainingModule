package com.cognizant.ProgramAndTraining.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "trainings")
public class Training {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long trainingId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "program_id", nullable = false)
    @NotNull(message = "Training must belong to a program")
    private Program program;

    /** External User Service reference */
    @NotNull(message = "User ID is required")
    private Long userId;

    private LocalDate completionDate;

    @NotBlank(message = "Training status is required")
    private String status;
}