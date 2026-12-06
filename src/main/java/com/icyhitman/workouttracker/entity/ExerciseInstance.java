package com.icyhitman.workouttracker.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "exercise_instance")
public class ExerciseInstance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "workout_instance_id")
    private WorkoutInstance workoutInstance;

    @OneToMany(mappedBy = "exerciseInstance", cascade = CascadeType.ALL , orphanRemoval = true)
    private List<SetInstance> setInstances;

    public void addSet(SetInstance setInstance) {
        if(this.getSetInstances()==null){
            this.setSetInstances(new ArrayList<>());
        }
        this.getSetInstances().add(setInstance);
        setInstance.setExerciseInstance(this);
    }
}
