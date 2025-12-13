package com.neuralnetwork.activation.adapter;

/**
 * Implémentation ancienne (legacy) de TanhActivation
 * Avec l'ancienne interface
 */
public class LegacyTanhActivation implements LegacyActivationFunction {

    @Override
    public double apply(double value) {
        return Math.tanh(value);
    }

    @Override
    public double diff(double value) {
        double tanhValue = Math.tanh(value);
        return 1.0 - (tanhValue * tanhValue);
    }
}

