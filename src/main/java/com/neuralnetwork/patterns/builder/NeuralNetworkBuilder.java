package com.neuralnetwork.patterns.builder;

import com.neuralnetwork.activation.ActivationFunction;
import com.neuralnetwork.activation.SigmoidActivation;
import com.neuralnetwork.network.NeuralNetwork;
import com.neuralnetwork.network.Layer;
import com.neuralnetwork.observer.NetworkObserver;
import java.util.ArrayList;
import java.util.List;

/**
 * Builder Pattern - Construction fluide du réseau de neurones
 * Permet une création progressive et lisible du réseau
 */
public class NeuralNetworkBuilder {

    private double learningRate = 0.1;
    private final List<LayerSpec> layerSpecs = new ArrayList<>();
    private final List<NetworkObserver> observers = new ArrayList<>();

    /**
     * Classe interne pour spécifier une couche
     */
    private static class LayerSpec {
        int size;
        Layer.LayerType type;
        ActivationFunction activation;

        LayerSpec(int size, Layer.LayerType type, ActivationFunction activation) {
            this.size = size;
            this.type = type;
            this.activation = activation;
        }
    }

    /**
     * Définit le taux d'apprentissage
     */
    public NeuralNetworkBuilder withLearningRate(double learningRate) {
        this.learningRate = learningRate;
        return this;
    }

    /**
     * Ajoute une couche d'entrée
     */
    public NeuralNetworkBuilder addInputLayer(int size) {
        layerSpecs.add(new LayerSpec(size, Layer.LayerType.INPUT, new SigmoidActivation()));
        return this;
    }

    /**
     * Ajoute une couche cachée
     */
    public NeuralNetworkBuilder addHiddenLayer(int size, ActivationFunction activation) {
        layerSpecs.add(new LayerSpec(size, Layer.LayerType.HIDDEN, activation));
        return this;
    }

    /**
     * Ajoute une couche de sortie
     */
    public NeuralNetworkBuilder addOutputLayer(int size, ActivationFunction activation) {
        layerSpecs.add(new LayerSpec(size, Layer.LayerType.OUTPUT, activation));
        return this;
    }

    /**
     * Ajoute un observateur
     */
    public NeuralNetworkBuilder addObserver(NetworkObserver observer) {
        observers.add(observer);
        return this;
    }

    /**
     * Construit le réseau avec la configuration spécifiée
     */
    public NeuralNetwork build() {
        if (layerSpecs.isEmpty()) {
            throw new IllegalStateException("Au moins une couche doit être ajoutée");
        }

        NeuralNetwork network = new NeuralNetwork(learningRate);

        // Ajouter les couches
        for (LayerSpec spec : layerSpecs) {
            Layer layer = new Layer(spec.size, spec.type, spec.activation);
            network.addLayer(layer);
        }

        // Ajouter les observateurs
        for (NetworkObserver observer : observers) {
            network.addObserver(observer);
        }

        return network;
    }

    @Override
    public String toString() {
        return String.format("NeuralNetworkBuilder[learningRate=%.2f, layers=%d, observers=%d]",
            learningRate, layerSpecs.size(), observers.size());
    }
}

