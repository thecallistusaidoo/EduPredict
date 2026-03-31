package com.studentperformance.studentperformance_web.service;

import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

import org.springframework.stereotype.Service;

import com.studentperformance.studentperformance_web.cleaner.DataCleaner;
import com.studentperformance.studentperformance_web.loader.CSVLoaderUtil;
import com.studentperformance.studentperformance_web.model.Student;
import com.studentperformance.studentperformance_web.modelio.ModelManager;
import com.studentperformance.studentperformance_web.modelselection.ModelSelector;
import com.studentperformance.studentperformance_web.predictor.StudentPredictor;
import com.studentperformance.studentperformance_web.weka.WekaConverter;

import weka.classifiers.Classifier;
import weka.classifiers.Evaluation;
import weka.core.Instances;

@Service
public class MLService {

    // Path where the model will be saved or loaded from
    private static final String MODEL_PATH = "models/student-performance.model";

    // Training dataset used to train or evaluate the ML model
    private static final String TRAINING_DATA = "data/training.csv";

    /**
     * Main prediction method called when a CSV file is uploaded
     */
    public Map<String, Object> predictFromCSV(String csvPath) throws Exception {

        // -------------------------------------------------------------
        // 1. LOAD TRAINING DATA
        // -------------------------------------------------------------
        List<Student> trainingStudents = CSVLoaderUtil.loadStudents(TRAINING_DATA);

        if (trainingStudents.isEmpty()) {
            throw new IllegalArgumentException("Training dataset is empty.");
        }

        // Clean missing/invalid values
        DataCleaner.clean(trainingStudents);

        // Convert training Students → Weka Instances
        Instances trainingDataset = WekaConverter.convert(trainingStudents);

        // -------------------------------------------------------------
        // 2. LOAD PREDICTION DATA
        // -------------------------------------------------------------
        List<Student> students = CSVLoaderUtil.loadStudents(csvPath);

        if (students.isEmpty()) {
            throw new IllegalArgumentException("Uploaded CSV has no student records.");
        }

        // Clean prediction data
        DataCleaner.clean(students);

        // Convert to Weka Instances
        Instances predictionDataset = WekaConverter.convert(students);

        // -------------------------------------------------------------
        // 3. LOAD OR TRAIN MODEL
        // -------------------------------------------------------------
        Classifier model;
        File modelFile = new File(MODEL_PATH);

        // If model exists → load it
        if (modelFile.exists()) {
            model = ModelManager.loadModel(MODEL_PATH);

        } else {
            // Create folder if missing
            File modelFolder = new File("models");
            if (!modelFolder.exists()) modelFolder.mkdirs();

            // Train best model (RandomForest, J48, NaiveBayes test)
            model = ModelSelector.selectBestModel(trainingDataset);

            // Save trained model for future use
            ModelManager.saveModel(model, MODEL_PATH);
        }

        // -------------------------------------------------------------
        // 4. EVALUATE MODEL ACCURACY USING CROSS VALIDATION
        // -------------------------------------------------------------
        Evaluation evaluation = new Evaluation(trainingDataset);

        // Use 10 folds or less if dataset is small
        int folds = Math.min(10, trainingDataset.numInstances());

        evaluation.crossValidateModel(model, trainingDataset, folds, new Random(1));

        double accuracy = evaluation.pctCorrect();   // accuracy in %

        // -------------------------------------------------------------
        // 5. PREDICT FOR EACH STUDENT
        // -------------------------------------------------------------
        StudentPredictor predictor = new StudentPredictor(model, predictionDataset);

        List<Map<String, Object>> predictionList = new ArrayList<>();

        int passCount = 0;
        int failCount = 0;

        double totalAttendance = 0;
        double totalGrade = 0;
        double totalTestScore = 0;

        for (Student s : students) {

            // Pass / Fail prediction
            String result = predictor.predict(s.attendance, s.grade, s.testScore);

            if ("Pass".equalsIgnoreCase(result)) passCount++;
            else failCount++;

            // Stats
            totalAttendance += s.attendance;
            totalGrade += s.grade;
            totalTestScore += s.testScore;

            // Prepare response row
            Map<String, Object> row = new LinkedHashMap<>();
            row.put("studentId", s.studentId);
            row.put("attendance", s.attendance);
            row.put("grade", s.grade);
            row.put("testScore", s.testScore);
            row.put("prediction", result);

            predictionList.add(row);
        }

        // -------------------------------------------------------------
        // 6. SUMMARY STATISTICS
        // -------------------------------------------------------------
        int totalStudents = students.size();

        double passRate = (passCount * 100.0 / totalStudents);
        double avgAttendance = (totalAttendance / totalStudents);
        double avgGrade = (totalGrade / totalStudents);
        double avgTestScore = (totalTestScore / totalStudents);

        Map<String, Object> summary = new LinkedHashMap<>();
        summary.put("totalStudents", totalStudents);
        summary.put("passCount", passCount);
        summary.put("failCount", failCount);
        summary.put("passRate", passRate);
        summary.put("avgAttendance", avgAttendance);
        summary.put("avgGrade", avgGrade);
        summary.put("avgTestScore", avgTestScore);

        // -------------------------------------------------------------
        // 7. MODEL INFO (shown on dashboard)
        // -------------------------------------------------------------
        Map<String, Object> modelInfo = new LinkedHashMap<>();
        modelInfo.put("modelName", model.getClass().getSimpleName());
        modelInfo.put("trainingRecords", trainingStudents.size());
        modelInfo.put("accuracy", accuracy);

        // -------------------------------------------------------------
        // 8. FINAL RESPONSE
        // -------------------------------------------------------------
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("success", true);
        response.put("message", "Prediction completed successfully");
        response.put("summary", summary);
        response.put("predictions", predictionList);
        response.put("modelInfo", modelInfo);

        return response;
    }
}