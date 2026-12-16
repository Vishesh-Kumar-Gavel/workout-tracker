package com.icyhitman.workouttracker.service;

import com.icyhitman.workouttracker.dto.WorkoutLogRequest;
import com.icyhitman.workouttracker.repository.WorkoutLogRepo;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verifyNoInteractions;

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
}
