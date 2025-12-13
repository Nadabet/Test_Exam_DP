package com.neuralnetwork.patterns.memento;

import java.util.ArrayList;
import java.util.List;

/**
 * Memento pour une couche
 */
public class LayerMemento {

    private final int size;
    private final String layerType;
    private final List<NeuronMemento> neuronMementos;

    public LayerMemento(int size, String layerType, List<NeuronMemento> neuronMementos) {
        this.size = size;
        this.layerType = layerType;
        this.neuronMementos = new ArrayList<>(neuronMementos);
    }

    public int getSize() {
        return size;
    }

    public String getLayerType() {
        return layerType;
    }

    public List<NeuronMemento> getNeuronMementos() {
        return new ArrayList<>(neuronMementos);
    }
}

