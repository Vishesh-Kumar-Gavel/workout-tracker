package com.icyhitman.workouttracker.dto;

import lombok.Data;

@Data
public class ExerciseSetRequest {
	Integer setId;
	int setOrder;
	boolean isWeighted;
	double weight ;
	
	boolean isTimed ;
	int durationSeconds ;
	
	int reps;
}
