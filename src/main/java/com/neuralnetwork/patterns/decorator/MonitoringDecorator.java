package com.neuralnetwork.patterns.decorator;

import com.neuralnetwork.activation.ActivationFunction;

/**
 * Décorateur de monitoring - Suit les appels de la fonction d'activation
 */
public class MonitoringDecorator extends ActivationDecorator {

    private long callCount = 0;
    private double minValue = Double.MAX_VALUE;
    private double maxValue = Double.MIN_VALUE;

    public MonitoringDecorator(ActivationFunction wrappedFunction) {
        super(wrappedFunction);
    }

    @Override
    public double activate(double input) {
        double result = wrappedFunction.activate(input);
        callCount++;
        minValue = Math.min(minValue, result);
        maxValue = Math.max(maxValue, result);
        return result;
    }

    @Override
    public String getName() {
        return "Monitored[" + wrappedFunction.getName() + "]";
    }

    public long getCallCount() {
        return callCount;
    }

    public double getMinValue() {
        return minValue;
    }

    public double getMaxValue() {
        return maxValue;
    }

    public void resetStatistics() {
        callCount = 0;
        minValue = Double.MAX_VALUE;
        maxValue = Double.MIN_VALUE;
    }

    public void printStatistics() {
        System.out.printf("[MONITORING] %s - Appels: %d, Min: %.4f, Max: %.4f%n",
            getName(), callCount, minValue, maxValue);
    }
}

