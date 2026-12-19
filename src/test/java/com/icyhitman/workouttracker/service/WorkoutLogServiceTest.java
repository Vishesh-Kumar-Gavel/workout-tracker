package com.icyhitman.workouttracker.service;

import com.icyhitman.workouttracker.dto.WorkoutLogRequest;
import com.icyhitman.workouttracker.dto.ExerciseLogResponse;
import com.icyhitman.workouttracker.dto.SetLogResponse;
import com.icyhitman.workouttracker.dto.WorkoutLogResponse;
import com.icyhitman.workouttracker.entity.ExerciseInstance;
import com.icyhitman.workouttracker.entity.SetInstance;
import com.icyhitman.workouttracker.entity.WorkoutInstance;
import com.icyhitman.workouttracker.entity.WorkoutLog;
import com.icyhitman.workouttracker.repository.WorkoutLogRepo;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class WorkoutLogServiceTest {
    @Mock
    private WorkoutLogRepo workoutLogRepo;

    @InjectMocks
    private WorkoutLogService workoutLogService;

    @Test
    void endTimeShouldAfterStartTime(){
        WorkoutLogRequest request = new WorkoutLogRequest();
        request.setStartTime(Instant.parse("2026-12-06T10:00:00Z"));
        request.setEndTime(Instant.parse("2026-12-06T09:30:00Z"));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                ()->workoutLogService.logWorkout(request));

        assertEquals("End time must be after start time",exception.getMessage());
        verifyNoInteractions(workoutLogRepo);

    }
    @Test
    void shouldThrowException_whenEndTimeEqualsStartTime(){
        WorkoutLogRequest request = new WorkoutLogRequest();
        request.setStartTime(Instant.parse("2026-12-06T10:00:00Z"));
        request.setEndTime(Instant.parse("2026-12-06T10:00:00Z"));

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class,
                ()->workoutLogService.logWorkout(request));

        assertEquals("End time must be after start time",exception.getMessage());
        verifyNoInteractions(workoutLogRepo);
    }

    @Test
    void shouldReturnWorkoutAndNestedExerciseSetDetails() {
        Instant startTime = Instant.parse("2026-12-06T10:00:00Z");
        Instant endTime = Instant.parse("2026-12-06T11:00:00Z");

        SetInstance set = new SetInstance();
        set.setId(3);
        set.setSetOrderNo(2);
        set.setReps(8);
        set.setWeight(72.5);

        ExerciseInstance exercise = new ExerciseInstance();
        exercise.setId(2);
        exercise.setName("Bench Press");
        exercise.addSet(set);

        WorkoutInstance workout = new WorkoutInstance();
        workout.setName("Push Day");
        workout.addExercise(exercise);

        WorkoutLog workoutLog = new WorkoutLog();
        workoutLog.setId(1);
        workoutLog.setStartTime(startTime);
        workoutLog.setEndTime(endTime);
        workoutLog.setWorkoutInstance(workout);
        when(workoutLogRepo.findAll()).thenReturn(List.of(workoutLog));

        List<WorkoutLogResponse> responses = workoutLogService.getAllWorkouts();

        assertEquals(1, responses.size());
        WorkoutLogResponse response = responses.getFirst();
        assertEquals(1, response.getId());
        assertEquals("Push Day", response.getName());
        assertEquals(startTime, response.getStartTime());
        assertEquals(endTime, response.getEndTime());

        List<ExerciseLogResponse> exercises = response.getExercisesLogRes();
        assertEquals(1, exercises.size());
        assertEquals(2, exercises.getFirst().getId());
        assertEquals("Bench Press", exercises.getFirst().getName());

        List<SetLogResponse> sets = exercises.getFirst().getSetLogResponseList();
        assertEquals(1, sets.size());
        assertEquals(3, sets.getFirst().getId());
        assertEquals(2, sets.getFirst().getSetOrder());
        assertEquals(8, sets.getFirst().getReps());
        assertEquals(72.5, sets.getFirst().getWeight(), 0.0001);
    }

    @Test
    void shouldReturnEmptyListWhenNoWorkoutLogsExist() {
        when(workoutLogRepo.findAll()).thenReturn(List.of());

        assertTrue(workoutLogService.getAllWorkouts().isEmpty());
    }
}
