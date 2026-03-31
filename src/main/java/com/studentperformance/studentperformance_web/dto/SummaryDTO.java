package com.studentperformance.studentperformance_web.dto;

public class SummaryDTO {

    private int totalStudents;
    private int passCount;
    private int failCount;
    private double passRate;
    private double avgAttendance;
    private double avgGrade;
    private double avgTestScore;

    public SummaryDTO(int totalStudents, int passCount, int failCount,
                      double passRate, double avgAttendance,
                      double avgGrade, double avgTestScore) {
        this.totalStudents = totalStudents;
        this.passCount = passCount;
        this.failCount = failCount;
        this.passRate = passRate;
        this.avgAttendance = avgAttendance;
        this.avgGrade = avgGrade;
        this.avgTestScore = avgTestScore;
    }

    public int getTotalStudents() {
        return totalStudents;
    }

    public int getPassCount() {
        return passCount;
    }

    public int getFailCount() {
        return failCount;
    }

    public double getPassRate() {
        return passRate;
    }

    public double getAvgAttendance() {
        return avgAttendance;
    }

    public double getAvgGrade() {
        return avgGrade;
    }

    public double getAvgTestScore() {
        return avgTestScore;
    }
}