package com.icyhitman.workouttracker.repository;

import com.icyhitman.workouttracker.entity.WorkoutLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkoutLogRepo extends JpaRepository<WorkoutLog,Integer> {

}
