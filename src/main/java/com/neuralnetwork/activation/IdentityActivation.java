package com.neuralnetwork.activation;

/**
 * Fonction d'activation Identité (fonction linéaire)
 */
public class IdentityActivation implements ActivationFunction {

    @Override
    public double activate(double input) {
        return input;
    }

    @Override
    public double derivative(double output) {
        return 1.0;
    }

    @Override
    public String getName() {
        return "Identity";
    }
}

