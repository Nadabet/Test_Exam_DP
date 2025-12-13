package com.neuralnetwork.patterns.decorator;

import com.neuralnetwork.activation.ActivationFunction;

/**
 * Decorator Pattern - Décorateur pour les fonctions d'activation
 * Ajoute des fonctionnalités sans modifier les classes d'origine
 */
public abstract class ActivationDecorator implements ActivationFunction {

    protected final ActivationFunction wrappedFunction;

    public ActivationDecorator(ActivationFunction wrappedFunction) {
        this.wrappedFunction = wrappedFunction;
    }

    @Override
    public double activate(double input) {
        return wrappedFunction.activate(input);
    }

    @Override
    public double derivative(double output) {
        return wrappedFunction.derivative(output);
    }

    @Override
    public String getName() {
        return wrappedFunction.getName();
    }
}

