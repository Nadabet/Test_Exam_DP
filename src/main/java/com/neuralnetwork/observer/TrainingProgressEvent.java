package com.neuralnetwork.observer;

/**
 * Événement de progression d'entraînement
 */
public class TrainingProgressEvent {

    private final int epoch;
    private final double error;
    private final double accuracy;
    private final long timestamp;

    public TrainingProgressEvent(int epoch, double error, double accuracy) {
        this.epoch = epoch;
        this.error = error;
        this.accuracy = accuracy;
        this.timestamp = System.currentTimeMillis();
    }

    public int getEpoch() {
        return epoch;
    }

    public double getError() {
        return error;
    }

    public double getAccuracy() {
        return accuracy;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("TrainingProgressEvent[epoch=%d, error=%.6f, accuracy=%.4f]",
            epoch, error, accuracy);
    }
}

