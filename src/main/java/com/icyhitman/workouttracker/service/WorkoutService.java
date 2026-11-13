package com.icyhitman.workouttracker.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.icyhitman.workouttracker.entity.Exercise;
import com.icyhitman.workouttracker.entity.ExerciseSet;
import com.icyhitman.workouttracker.entity.Workout;
import com.icyhitman.workouttracker.repository.WorkoutRepository;
import com.icyhitman.workouttracker.dto.ExerciseRequest;
import com.icyhitman.workouttracker.dto.ExerciseSetRequest;
import com.icyhitman.workouttracker.dto.WorkoutRequest;

import com.icyhitman.workouttracker.service.WorkoutService;

@Service()
public class WorkoutService {
	@Autowired
	private WorkoutRepository workoutRepository ;
	
	public  WorkoutRequest createWorkout(WorkoutRequest workoutRequest) {
		Workout workout = new Workout(workoutRequest.getName());
		if(workoutRequest.getExercises()!= null) {
			for(ExerciseRequest exercise : workoutRequest.getExercises()) {
				Exercise ex =  new Exercise();
				ex.setName(exercise.getName());
				List<ExerciseSet>setList = new ArrayList<ExerciseSet>();
				for(int i=0;i< exercise.getSets().length;i++) {
					setList.add(new ExerciseSet());
					setList.get(i).setReps(exercise.getSets()[i].getReps());
					setList.get(i).setWeight(exercise.getSets()[i].getWeight());
					setList.get(i).setExercise(ex);
				}
				ex.setSets(setList);
				workout.addExercise(ex);
			}
		}
		
		workoutRepository.save(workout);
		return new WorkoutRequest();
	
	}
	public WorkoutRequest find(String workoutId) {
		Workout w= workoutRepository.findById(Integer.parseInt(workoutId));
		List<ExerciseRequest> workoutRequestExercises = new ArrayList<>();
		new WorkoutRequest().setName(w.getName());
		new WorkoutRequest().setId(w.getId());
		for(Exercise e : w.getExercises()) {
			ExerciseRequest e1 = new ExerciseRequest();
			e1.setId(e.getId());
			e1.setName(e.getName());
			ExerciseSetRequest [] sets = new ExerciseSetRequest[e.getSets().size()];
			for(int i = 0;i<e.getSets().size();i++) {
				sets[i] = new ExerciseSetRequest();
				sets[i].setReps(e.getSets().get(i).getReps());
				sets[i].setWeight(e.getSets().get(i).getWeight());
				
			}
			e1.setSets(sets);
			workoutRequestExercises.add(e1);
		}
		WorkoutRequest res = new WorkoutRequest();
		res.setName(w.getName());
		res.setExercises(workoutRequestExercises);
		res.setId(w.getId());
		return res;
	}
	public List<WorkoutRequest> findAll(){
		List<Workout> workouts = workoutRepository.findAll();
		List<WorkoutRequest> workoutRequests = new ArrayList<>();
		for(Workout w : workouts) {
			WorkoutRequest workoutRequest = new WorkoutRequest();
			List<ExerciseRequest> workoutRequestExercises = new ArrayList<>();
			workoutRequest.setName(w.getName());
			workoutRequest.setId(w.getId());
			for(Exercise e : w.getExercises()) {
				ExerciseRequest e1 = new ExerciseRequest();
				e1.setId(e.getId());
				e1.setName(e.getName());
				ExerciseSetRequest [] sets = new ExerciseSetRequest[e.getSets().size()];
				for(int i = 0;i<e.getSets().size();i++) {
					sets[i] = new ExerciseSetRequest();
					sets[i].setReps(e.getSets().get(i).getReps());
					sets[i].setWeight(e.getSets().get(i).getWeight());
					
				}
				workoutRequestExercises.add(e1);
			}
			workoutRequest.setExercises(workoutRequestExercises);
			workoutRequests.add(workoutRequest);
		}
		return workoutRequests;
	}
	
	public Boolean deleteWorkout(String workoutName) {
		Workout workout = workoutRepository.findById(Integer.parseInt(workoutName));
		workoutRepository.deleteById(workout.getId());
		return true;		
	}
}













