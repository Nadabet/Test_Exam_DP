package com.neuralnetwork.patterns.decorator;

import com.neuralnetwork.activation.ActivationFunction;

/**
 * Décorateur de clipping - Limite les valeurs entre -1 et 1
 */
public class ClippingDecorator extends ActivationDecorator {

    private final double lowerBound;
    private final double upperBound;

    public ClippingDecorator(ActivationFunction wrappedFunction) {
        this(wrappedFunction, -1.0, 1.0);
    }

    public ClippingDecorator(ActivationFunction wrappedFunction, double lowerBound, double upperBound) {
        super(wrappedFunction);
        this.lowerBound = lowerBound;
        this.upperBound = upperBound;
    }

    @Override
    public double activate(double input) {
        double result = wrappedFunction.activate(input);
        return Math.max(lowerBound, Math.min(upperBound, result));
    }

    @Override
    public String getName() {
        return "Clipped[" + wrappedFunction.getName() + "]";
    }
}

