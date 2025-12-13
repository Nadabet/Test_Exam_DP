package com.neuralnetwork.patterns.memento;

import java.util.ArrayList;
import java.util.List;

/**
 * Memento Pattern - Sauvegarde et restauration d'état
 * Classe représentant un snapshot du réseau
 */
public class NetworkMemento {

    private final double learningRate;
    private final String networkState;
    private final List<LayerMemento> layerMementos;
    private final long timestamp;

    public NetworkMemento(double learningRate, String networkState, List<LayerMemento> layerMementos) {
        this.learningRate = learningRate;
        this.networkState = networkState;
        this.layerMementos = new ArrayList<>(layerMementos);
        this.timestamp = System.currentTimeMillis();
    }

    public double getLearningRate() {
        return learningRate;
    }

    public String getNetworkState() {
        return networkState;
    }

    public List<LayerMemento> getLayerMementos() {
        return new ArrayList<>(layerMementos);
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("NetworkMemento[state=%s, learningRate=%.4f, layers=%d, timestamp=%d]",
            networkState, learningRate, layerMementos.size(), timestamp);
    }
}

