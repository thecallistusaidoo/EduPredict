package com.studentperformance.studentperformance_web.model;

// Simple student data model
public class Student {

    public String studentId;
    public double attendance;
    public double grade;
    public double testScore;
    public String result;

    // Constructor
    public Student(String studentId, double attendance, double grade, double testScore, String result) {

        this.studentId = studentId;
        this.attendance = attendance;
        this.grade = grade;
        this.testScore = testScore;
        this.result = result;
    }
}