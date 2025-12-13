package com.neuralnetwork.patterns.memento;

import java.util.ArrayList;
import java.util.List;

/**
 * Memento pour un neurone
 */
public class NeuronMemento {

    private final int index;
    private final double value;
    private final double bias;
    private final List<Double> weights;

    public NeuronMemento(int index, double value, double bias, List<Double> weights) {
        this.index = index;
        this.value = value;
        this.bias = bias;
        this.weights = new ArrayList<>(weights);
    }

    public int getIndex() {
        return index;
    }

    public double getValue() {
        return value;
    }

    public double getBias() {
        return bias;
    }

    public List<Double> getWeights() {
        return new ArrayList<>(weights);
    }
}

