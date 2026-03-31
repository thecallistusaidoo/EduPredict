package com.studentperformance.studentperformance_web.cleaner;

import java.util.List;
import com.studentperformance.studentperformance_web.model.Student;

public class DataCleaner {

    // Clean the dataset values
    public static void clean(List<Student> students) {

        for (Student s : students) {

            // Fix invalid values (e.g., -5 or 150)
            s.attendance = fixValue(s.attendance);
            s.grade = fixValue(s.grade);
            s.testScore = fixValue(s.testScore);

            // Normalize result field — any non-"Pass" becomes "Fail"
            if (!s.result.equalsIgnoreCase("Pass")) {
                s.result = "Fail";
            }
        }
    }

    // Enforce valid number range 0–100
    private static double fixValue(double v) {

        if (v < 0) return 50;   // If negative, replace with neutral value
        if (v > 100) return 100;

        return v;
    }
}