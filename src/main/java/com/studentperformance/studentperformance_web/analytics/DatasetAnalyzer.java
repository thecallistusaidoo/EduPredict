package com.studentperformance.studentperformance_web.analytics;

import java.util.List;
import com.studentperformance.studentperformance_web.model.Student;

public class DatasetAnalyzer {

    // Main method to analyze the dataset
    public static void analyze(List<Student> students) {

        int total = students.size();   // Total number of students
        int pass = 0;                  // Count students who passed
        int fail = 0;                  // Count students who failed

        double totalAttendance = 0;    // Sum of attendance
        double totalGrade = 0;         // Sum of grades
        double totalScore = 0;         // Sum of test scores

        // Loop through all student records
        for (Student s : students) {

            totalAttendance += s.attendance;
            totalGrade += s.grade;
            totalScore += s.testScore;

            // Check if student passed or failed
            if (s.result.equalsIgnoreCase("Pass")) {
                pass++;
            } else {
                fail++;
            }
        }

        // Compute pass rate
        double passRate = (pass * 100.0) / total;

        // Print results
        System.out.println("\nDataset Analytics");
        System.out.println("-----------------");
        System.out.println("Total Students: " + total);
        System.out.println("Pass: " + pass);
        System.out.println("Fail: " + fail);
        System.out.println("Pass Rate: " + String.format("%.2f", passRate) + "%");
        System.out.println("\nAverage Attendance: " +
                String.format("%.2f", totalAttendance / total));
        System.out.println("Average Grade: " +
                String.format("%.2f", totalGrade / total));
        System.out.println("Average Test Score: " +
                String.format("%.2f", totalScore / total));
    }
}