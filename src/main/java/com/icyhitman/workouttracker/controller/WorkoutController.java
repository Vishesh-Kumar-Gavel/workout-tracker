package com.icyhitman.workouttracker.controller;
import com.icyhitman.workouttracker.dto.WorkoutLogRequest;
import com.icyhitman.workouttracker.dto.WorkoutLogResponse;
import com.icyhitman.workouttracker.dto.WorkoutRequest;

import java.util.List;

import com.icyhitman.workouttracker.service.WorkoutLogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.icyhitman.workouttracker.service.WorkoutService;

@RestController
@RequestMapping(value = "/workouts")
public class WorkoutController {
	 @Autowired
	 private WorkoutService workoutService;

	 @Autowired
	 private WorkoutLogService workoutLogService;

	 @GetMapping
	 public List<WorkoutRequest> findAll(){
		 return workoutService.findAll();
	 }
	 @GetMapping(params = "routineId")
	 public WorkoutRequest findWorkout(@RequestParam(name = "routineId", required = false) String workoutId){
		 return workoutService.find(workoutId);
	 }
	 
	 @PostMapping
	 public WorkoutRequest createWorkout(@RequestBody WorkoutRequest workout) {		 
		 return workoutService.createWorkout(workout);
	 }
	 @PostMapping("/log")
	 public WorkoutLogResponse logWorkout(@RequestBody WorkoutLogRequest workoutLog){

		 return workoutLogService.logWorkout(workoutLog);
	 }
	 @GetMapping("/log")
	 public List<WorkoutLogResponse> getWorkout(){
		 return workoutLogService.getAllWorkouts();
	 }

	 @DeleteMapping
	 public Boolean deleteWorkout(@RequestBody String workoutId) {
		 return workoutService.deleteWorkout(workoutId);
	 }
}
