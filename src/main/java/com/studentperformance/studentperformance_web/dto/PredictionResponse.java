package com.studentperformance.studentperformance_web.dto;

import java.util.List;

public class PredictionResponse {
    private boolean success;
    private String message;
    private SummaryDTO summary;
    private List<PredictionRecord> predictions;
    private ModelInfoDTO modelInfo;

    public PredictionResponse() {
    }

    public PredictionResponse(boolean success, String message, SummaryDTO summary,
                              List<PredictionRecord> predictions, ModelInfoDTO modelInfo) {
        this.success = success;
        this.message = message;
        this.summary = summary;
        this.predictions = predictions;
        this.modelInfo = modelInfo;
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public SummaryDTO getSummary() {
        return summary;
    }

    public void setSummary(SummaryDTO summary) {
        this.summary = summary;
    }

    public List<PredictionRecord> getPredictions() {
        return predictions;
    }

    public void setPredictions(List<PredictionRecord> predictions) {
        this.predictions = predictions;
    }

    public ModelInfoDTO getModelInfo() {
        return modelInfo;
    }

    public void setModelInfo(ModelInfoDTO modelInfo) {
        this.modelInfo = modelInfo;
    }
}