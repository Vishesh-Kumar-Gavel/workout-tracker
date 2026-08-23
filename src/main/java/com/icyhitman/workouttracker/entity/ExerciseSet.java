package com.icyhitman.workouttracker.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Entity
@NoArgsConstructor
@Table(name = "exercise_set")
public class ExerciseSet {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Integer setId;
	
	boolean isWeighted;
	double weight ;
	
	boolean isTimed ;
	int durationSeconds ;
	
	int reps;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "id",nullable= false)
	Exercise exercise;
}
