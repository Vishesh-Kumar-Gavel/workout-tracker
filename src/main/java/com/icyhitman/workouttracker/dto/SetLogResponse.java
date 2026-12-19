package com.icyhitman.workouttracker.dto;

import lombok.Data;

@Data
public class SetLogResponse {
    int id;
    int setOrder;
    double weight;
    int reps;
}
