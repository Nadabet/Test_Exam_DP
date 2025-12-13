package com.neuralnetwork.activation.adapter;

import com.neuralnetwork.activation.ActivationFunction;

/**
 * Adapter Pattern - Adaptateur permettant d'utiliser l'ancienne interface
 * avec la nouvelle interface ActivationFunction
 */
public class LegacyActivationAdapter implements ActivationFunction {

    private final LegacyActivationFunction legacyFunction;
    private final String name;

    public LegacyActivationAdapter(LegacyActivationFunction legacyFunction, String name) {
        this.legacyFunction = legacyFunction;
        this.name = name;
    }

    @Override
    public double activate(double input) {
        return legacyFunction.apply(input);
    }

    @Override
    public double derivative(double output) {
        return legacyFunction.diff(output);
    }

    @Override
    public String getName() {
        return name + " (Adapted)";
    }
}

