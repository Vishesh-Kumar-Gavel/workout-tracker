package com.icyhitman.workouttracker.configuration;

import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.icyhitman.workouttracker.entity.ExerciseDescription;
import com.icyhitman.workouttracker.repository.ExerciseRepo;
import com.opencsv.CSVReader;

@Component
public class ExerciseDataLoader implements ApplicationRunner {
	@Autowired
	private ExerciseRepo exerciseDescriptionRepo;

	@Override
	@Transactional
	public void run(ApplicationArguments args) throws Exception {

		if (exerciseDescriptionRepo.count() > 0)
			return;

		ClassPathResource exerciseDescData = new ClassPathResource("gym_exercise_dataset.csv");
		try (CSVReader reader = new CSVReader(new InputStreamReader(exerciseDescData.getInputStream()))){
			String[] line;
            reader.readNext(); // Skip header row

            List<ExerciseDescription> records = new ArrayList<>();
            while ((line = reader.readNext()) != null) {
                ExerciseDescription ed = new ExerciseDescription();
                ed.setName(line[1]);
                ed.setEquipment(line[2]);
                ed.setVariation(line[3]);
                ed.setUtility(line[4]);
                ed.setMechanics(line[5]);
                ed.setForce(line[6]);
                ed.setPreparation(line[7]);
                ed.setExecution(line[8]);
                ed.setTargetMuscle(line[9]);
                ed.setSynergistMuscle(line[10]);
                ed.setStabilizerMuscle(line[11]);
                ed.setAntagonistMuscle(line[12]);
                ed.setDynamicStabilizerMuscle(line[13]);
                ed.setMainMuscle(line[14]);
                ed.setDifficulty(parseInteger(line[15]));
                ed.setSecondaryMuscle(line[16]);
                ed.setParentId(parseInteger(line[17]));

                records.add(ed);
            }
            exerciseDescriptionRepo.saveAll(records);
		}
	}

	private Integer parseInteger(String val) {
        if (val == null || val.trim().isEmpty() || "NaN".equalsIgnoreCase(val.trim())) {
            return null;
        }
        try {
            return (int) Double.parseDouble(val.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
