package com.studentperformance.studentperformance_web.loader;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import com.studentperformance.studentperformance_web.model.Student;

public class CSVLoaderUtil {

    // Load students from CSV file
    @SuppressWarnings("ConvertToTryWithResources")
    public static List<Student> loadStudents(String path) throws Exception {

        List<Student> students = new ArrayList<>();

        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        br.readLine(); // Skip header row

        while ((line = br.readLine()) != null) {

            String[] parts = line.split(",");

            String studentId = parts[0];

            // Safely parse numeric values
            double attendance = parseDoubleSafe(parts[1]);
            double grade = parseDoubleSafe(parts[2]);
            double testScore = parseDoubleSafe(parts[3]);

            // If result column is missing → set to Unknown
            String result = parts.length > 4 ? parts[4] : "Unknown";

            students.add(new Student(studentId, attendance, grade, testScore, result));
        }

        br.close();

        return students;
    }

    // If number format fails → return -1 (invalid)
    private static double parseDoubleSafe(String value) {

        try {
            return Double.parseDouble(value);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}