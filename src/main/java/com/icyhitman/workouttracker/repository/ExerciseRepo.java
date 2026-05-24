package com.icyhitman.workouttracker.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.icyhitman.workouttracker.entity.ExerciseDescription;

@Repository
public interface ExerciseRepo extends JpaRepository<ExerciseDescription, Integer>{

	List<ExerciseDescription> findByNameContaining(String name);
	
	
}
