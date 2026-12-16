package com.icyhitman.workouttracker.service;

import com.icyhitman.workouttracker.dto.*;
import com.icyhitman.workouttracker.entity.*;
import com.icyhitman.workouttracker.repository.WorkoutLogRepo;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class WorkoutLogService {

    private final WorkoutLogRepo workoutLogRepo;

    public  WorkoutLogService(WorkoutLogRepo workoutLogRepo){
        this.workoutLogRepo = workoutLogRepo;
    }

    public WorkoutLogResponse logWorkout(WorkoutLogRequest workoutLogRequest){
        WorkoutLog workoutLog = new WorkoutLog();
        Instant startTime = workoutLogRequest.getStartTime();
        Instant endTime = workoutLogRequest.getEndTime();
        if(endTime.isBefore(startTime) || endTime.equals(startTime)){
            throw new IllegalArgumentException("End time must be after start time");
        }
        workoutLog.setStartTime(startTime);
        workoutLog.setEndTime(endTime);

        //setting workout object
        WorkoutInstance workoutInstance = new WorkoutInstance();
        workoutInstance.setName(workoutLogRequest.getWorkoutRequest().getName());
        for(ExerciseRequest exerciseRequest : workoutLogRequest.getWorkoutRequest().getExercises()) {
            ExerciseInstance exerciseInstance = createExerciseInstance(exerciseRequest);
            workoutInstance.addExercise(exerciseInstance);
        }
        workoutLog.setWorkoutInstance(workoutInstance);

        WorkoutLog savedWorkoutlog = workoutLogRepo.save(workoutLog);
        return new WorkoutLogResponse(
                savedWorkoutlog.getId(),
                savedWorkoutlog.getWorkoutInstance().getName()
        );
    }

    private static @NonNull ExerciseInstance createExerciseInstance(ExerciseRequest exerciseRequest) {
        ExerciseInstance exerciseInstance = new ExerciseInstance();
        exerciseInstance.setName(exerciseRequest.getName());
        int setOrder = 1;
        for (ExerciseSetRequest set : exerciseRequest.getSets()) {
            SetInstance setInstance = new SetInstance();
            setInstance.setSetOrderNo(setOrder++);
            setInstance.setReps(set.getReps());
            setInstance.setWeight(set.getWeight());
            exerciseInstance.addSet(setInstance);
        }
        return exerciseInstance;
    }
}
