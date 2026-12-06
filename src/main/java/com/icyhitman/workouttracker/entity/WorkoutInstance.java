package com.icyhitman.workouttracker.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@Entity
@Table(name = "workout_instance")
public class WorkoutInstance{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;

    @OneToMany(mappedBy = "workoutInstance",cascade = CascadeType.ALL, orphanRemoval = true)
    private List<ExerciseInstance> exerciseInstances;

    @OneToOne(mappedBy = "workoutInstance")
    private WorkoutLog workoutLog;

    public void addExercise(ExerciseInstance exerciseInstance){
        if(this.exerciseInstances==null) this.setExerciseInstances(new ArrayList<>());
        this.exerciseInstances.add(exerciseInstance);
        /*
         Hibernate Strictly reads foreign keys from the owning side
         In this case there are two entities WorkoutInstance and ExerciseInstance
         ExerciseInstance is the owning side so the foreign key should be set inside it.
        **/
        exerciseInstance.setWorkoutInstance(this);
    }
}
