package com.icyhitman.workouttracker.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "set_instance")
public class SetInstance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private int setOrderNo;
    private int reps;
    private double weight;

    @ManyToOne(fetch =FetchType.LAZY)
    @JoinColumn(name = "exercise_instance_id")
    private ExerciseInstance exerciseInstance;
}
