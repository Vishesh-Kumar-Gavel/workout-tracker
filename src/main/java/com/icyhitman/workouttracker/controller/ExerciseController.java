package com.icyhitman.workouttracker.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import com.icyhitman.workouttracker.entity.*;
import com.icyhitman.workouttracker.dto.ExerciseRequest;
import com.icyhitman.workouttracker.service.ExerciseService;

@RestController
@RequestMapping("/all/exercise/description")
public class ExerciseController {
	@Autowired
	private ExerciseService exerciseService;
	@GetMapping()
	public List<ExerciseDescription> getAllExerciseDescription(){
		return exerciseService.getAllExerciseDescription();
	}
	@GetMapping(params = "exerciseName")
	public List<ExerciseRequest> getAllExerciseDescriptionByName(@RequestParam String exerciseName){
		return exerciseService.getExerciseDescriptionByName(exerciseName);
	}
}
