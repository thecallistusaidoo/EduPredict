package com.studentperformance.studentperformance_web.dto;

public class PredictionRecord {

    private String studentId;
    private double attendance;
    private double grade;
    private double testScore;
    private String prediction;

    public PredictionRecord(String studentId, double attendance, double grade, double testScore, String prediction) {
        this.studentId = studentId;
        this.attendance = attendance;
        this.grade = grade;
        this.testScore = testScore;
        this.prediction = prediction;
    }

    public String getStudentId() {
        return studentId;
    }

    public double getAttendance() {
        return attendance;
    }

    public double getGrade() {
        return grade;
    }

    public double getTestScore() {
        return testScore;
    }

    public String getPrediction() {
        return prediction;
    }
}