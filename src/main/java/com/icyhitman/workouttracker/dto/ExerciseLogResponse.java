package com.icyhitman.workouttracker.dto;

import com.icyhitman.workouttracker.entity.SetInstance;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Data
public class ExerciseLogResponse {
    int id;
    String name;
    List<SetLogResponse> setLogResponseList;
}
