package com.neuralnetwork.network;

import com.neuralnetwork.activation.ActivationFunction;
import com.neuralnetwork.activation.IdentityActivation;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant une couche du réseau de neurones
 * Une couche peut être Input, Hidden ou Output
 */
public class Layer implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * Type de couche énumération
     */
    public enum LayerType {
        INPUT,
        HIDDEN,
        OUTPUT
    }

    private final List<Neuron> neurons;
    private final LayerType layerType;
    private final int size;

    /**
     * Construit une couche
     * @param size Le nombre de neurones
     * @param layerType Le type de couche
     * @param activationFunction La fonction d'activation
     */
    public Layer(int size, LayerType layerType, ActivationFunction activationFunction) {
        this.size = size;
        this.layerType = layerType;
        this.neurons = new ArrayList<>();

        // Pour la couche d'entrée, utiliser Identity
        ActivationFunction actualActivation = (layerType == LayerType.INPUT)
            ? new IdentityActivation()
            : activationFunction;

        for (int i = 0; i < size; i++) {
            neurons.add(new Neuron(i, actualActivation));
        }
    }

    /**
     * Connecte cette couche à la couche précédente
     * Crée les connexions entre les neurones
     * @param previousLayer La couche précédente
     */
    public void connectToPreviousLayer(Layer previousLayer) {
        if (layerType == LayerType.INPUT) {
            throw new IllegalStateException("Cannot connect input layer to previous layer");
        }

        for (Neuron neuron : neurons) {
            for (int i = 0; i < previousLayer.size; i++) {
                neuron.addInputConnection(new Connection());
            }
        }
    }

    /**
     * Traite les données d'entrée à travers la couche
     * @param inputs Les entrées (données brutes ou sortie de la couche précédente)
     * @return Les sorties des neurones
     */
    public double[] process(double[] inputs) {
        if (inputs.length != size && layerType != LayerType.INPUT) {
            if (inputs.length > 0 && inputs.length == neurons.get(0).getInputConnections().size()) {
                // Cas où nous processons via les connexions
                double[] outputs = new double[size];
                for (int i = 0; i < size; i++) {
                    outputs[i] = neurons.get(i).calculate(inputs);
                }
                return outputs;
            }
            throw new IllegalArgumentException(
                "Nombre d'entrées (" + inputs.length + ") ne correspond pas au nombre de neurones (" + size + ")"
            );
        }

        double[] outputs = new double[size];

        if (layerType == LayerType.INPUT) {
            // Pour la couche d'entrée, copier simplement les données
            for (int i = 0; i < size; i++) {
                outputs[i] = neurons.get(i).calculateDirect(inputs[i]);
            }
        } else {
            // Pour les autres couches, calculer via les connexions
            for (int i = 0; i < size; i++) {
                outputs[i] = neurons.get(i).calculate(inputs);
            }
        }

        return outputs;
    }

    public List<Neuron> getNeurons() {
        return neurons;
    }

    public LayerType getLayerType() {
        return layerType;
    }

    public int getSize() {
        return size;
    }

    @Override
    public String toString() {
        return String.format("Layer[type=%s, size=%d]", layerType, size);
    }
}

