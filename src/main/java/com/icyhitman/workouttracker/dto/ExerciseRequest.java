package com.icyhitman.workouttracker.dto;



import lombok.AllArgsConstructor;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class ExerciseRequest {
	Long id ;
	String name;
	ExerciseSetRequest[] sets;
	@Override
	public String toString() {
		return "ExerciseDTO [name=" + name + "]";
	}
}
	
