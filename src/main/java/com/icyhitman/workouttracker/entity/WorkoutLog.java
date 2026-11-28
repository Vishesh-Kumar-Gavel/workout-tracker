package com.icyhitman.workouttracker.entity;

import java.sql.Timestamp;

import jakarta.persistence.Entity;
import lombok.Data;


@Data
public class WorkoutLog {
	private Timestamp startTime;
	private Timestamp endTime;
	private int workoutId;
	private WorkoutInstance workoutInstance;
}
