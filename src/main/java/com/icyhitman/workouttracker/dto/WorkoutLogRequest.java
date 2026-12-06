package com.icyhitman.workouttracker.dto;

import lombok.Data;

import java.time.Instant;

@Data
public class WorkoutLogRequest {
    private long routineId;
    private Instant startTime;
    private Instant endTime;
    private String name;
    private WorkoutRequest workoutRequest;
}
