package com.studentperformance.studentperformance_web.dto;

public class ModelInfoDTO {
    private String modelName;
    private int trainingRecords;
    private double accuracy;

    public ModelInfoDTO() {
    }

    public ModelInfoDTO(String modelName, int trainingRecords, double accuracy) {
        this.modelName = modelName;
        this.trainingRecords = trainingRecords;
        this.accuracy = accuracy;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public int getTrainingRecords() {
        return trainingRecords;
    }

    public void setTrainingRecords(int trainingRecords) {
        this.trainingRecords = trainingRecords;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public void setAccuracy(double accuracy) {
        this.accuracy = accuracy;
    }
}