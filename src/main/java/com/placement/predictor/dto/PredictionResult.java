package com.placement.predictor.dto;

public class PredictionResult {

    private String status;
    private double probability;
    private String message;

    public PredictionResult(String status, double probability, String message) {
        this.status = status;
        this.probability = Math.round(probability * 10.0) / 10.0;
        this.message = message;
    }

    public String getStatus() { return status; }
    public double getProbability() { return probability; }
    public String getMessage() { return message; }
}