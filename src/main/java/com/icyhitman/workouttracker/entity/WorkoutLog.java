package com.icyhitman.workouttracker.entity;

import java.time.Instant;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "workout_log")
public class WorkoutLog {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private Instant startTime;

	private Instant endTime;

	@OneToOne( cascade = CascadeType.ALL ,orphanRemoval = true)
	@JoinColumn(name = "workout_instance_id")
	private WorkoutInstance workoutInstance;
}
