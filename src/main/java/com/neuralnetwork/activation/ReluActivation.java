package com.neuralnetwork.activation;

/**
 * Fonction d'activation ReLU (Rectified Linear Unit)
 */
public class ReluActivation implements ActivationFunction {

    @Override
    public double activate(double input) {
        return Math.max(0, input);
    }

    @Override
    public double derivative(double output) {
        return output > 0 ? 1.0 : 0.0;
    }

    @Override
    public String getName() {
        return "ReLU";
    }
}

