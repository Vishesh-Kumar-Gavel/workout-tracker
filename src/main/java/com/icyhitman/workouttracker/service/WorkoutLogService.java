package com.icyhitman.workouttracker.service;

import com.icyhitman.workouttracker.dto.*;
import com.icyhitman.workouttracker.entity.*;
import com.icyhitman.workouttracker.repository.WorkoutLogRepo;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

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
        return toWorkoutLogResponse(savedWorkoutlog);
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

    @Transactional(readOnly = true)
    public List<WorkoutLogResponse> getAllWorkouts() {
        List<WorkoutLog> workouts = workoutLogRepo.findAll();
        ArrayList<WorkoutLogResponse> response = new ArrayList<>();
        for (WorkoutLog workoutLog : workouts) {
            response.add(toWorkoutLogResponse(workoutLog));
        }
        return response;
    }

    private static WorkoutLogResponse toWorkoutLogResponse(WorkoutLog workoutLog) {
        List<ExerciseLogResponse> exercises = new ArrayList<>();
        List<ExerciseInstance> exerciseInstances =
                workoutLog.getWorkoutInstance().getExerciseInstances();
        if (exerciseInstances != null) {
            for (ExerciseInstance exerciseInstance : exerciseInstances) {
                List<SetLogResponse> sets = new ArrayList<>();
                List<SetInstance> setInstances = exerciseInstance.getSetInstances();
                if (setInstances != null) {
                    for (SetInstance setInstance : setInstances) {
                        SetLogResponse setResponse = new SetLogResponse();
                        setResponse.setId(setInstance.getId());
                        setResponse.setSetOrder(setInstance.getSetOrderNo());
                        setResponse.setWeight(setInstance.getWeight());
                        setResponse.setReps(setInstance.getReps());
                        sets.add(setResponse);
                    }
                }

                ExerciseLogResponse exerciseResponse = new ExerciseLogResponse();
                exerciseResponse.setId(exerciseInstance.getId());
                exerciseResponse.setName(exerciseInstance.getName());
                exerciseResponse.setSetLogResponseList(sets);
                exercises.add(exerciseResponse);
            }
        }

        return new WorkoutLogResponse(
                workoutLog.getId(),
                workoutLog.getWorkoutInstance().getName(),
                workoutLog.getStartTime(),
                workoutLog.getEndTime(),
                exercises
        );
    }
}
