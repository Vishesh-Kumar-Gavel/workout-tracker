package com.icyhitman.workouttracker.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class WorkoutLogResponse {
    int id;
    String name;

    Instant startTime;
    Instant endTime;

    List<ExerciseLogResponse> exercisesLogRes;
}
