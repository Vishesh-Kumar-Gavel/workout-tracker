package com.icyhitman.workouttracker.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.icyhitman.workouttracker.dto.ExerciseRequest;
import com.icyhitman.workouttracker.entity.ExerciseDescription;
import com.icyhitman.workouttracker.repository.ExerciseRepo;

@Service
public class ExerciseService {
	@Autowired
	private ExerciseRepo exerciseRepo;
	
	public List<ExerciseDescription>getAllExerciseDescription() {
		
		List<ExerciseDescription> exerciseDescriptionList = exerciseRepo.findAll();
		return exerciseDescriptionList;
	}
	
	public List<ExerciseRequest> getExerciseDescriptionByName(String exerciseName) {
		List<ExerciseDescription> edList = exerciseRepo.findByNameContaining(exerciseName);
		List<ExerciseRequest> erList = new ArrayList<>();
		for(ExerciseDescription ed : edList){
			ExerciseRequest er = new ExerciseRequest();  
			er.setId((long)ed.getId());
			er.setName(ed.getName());
			erList.add(er);
		}
		return erList;
	}
}
