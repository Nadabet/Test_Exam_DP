package com.neuralnetwork.activation;

/**
 * Fonction d'activation Sigmoïde
 */
public class SigmoidActivation implements ActivationFunction {

    @Override
    public double activate(double input) {
        return 1.0 / (1.0 + Math.exp(-input));
    }

    @Override
    public double derivative(double output) {
        return output * (1.0 - output);
    }

    @Override
    public String getName() {
        return "Sigmoid";
    }
}

