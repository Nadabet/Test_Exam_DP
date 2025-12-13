package com.neuralnetwork.network;

import com.neuralnetwork.activation.ActivationFunction;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe représentant un neurone dans le réseau
 * Contient les connexions entrantes et applique la fonction d'activation
 */
public class Neuron implements Serializable {

    private static final long serialVersionUID = 1L;

    private double value;
    private double delta;
    private double bias;
    private double biasDelta;
    private final List<Connection> inputConnections;
    private final ActivationFunction activationFunction;
    private final int index;

    /**
     * Construit un neurone
     * @param index L'index du neurone dans sa couche
     * @param activationFunction La fonction d'activation
     */
    public Neuron(int index, ActivationFunction activationFunction) {
        this.index = index;
        this.activationFunction = activationFunction;
        this.inputConnections = new ArrayList<>();
        this.bias = Math.random() * 2 - 1;
        this.value = 0;
        this.delta = 0;
        this.biasDelta = 0;
    }

    /**
     * Ajoute une connexion entrante
     * @param connection La connexion à ajouter
     */
    public void addInputConnection(Connection connection) {
        inputConnections.add(connection);
    }

    /**
     * Calcule la sortie du neurone: Y = activation(Σ(Xi * Wi) + bias)
     * @param inputs Les entrées du neurone
     * @return La valeur de sortie activée
     */
    public double calculate(double[] inputs) {
        if (inputs.length != inputConnections.size()) {
            throw new IllegalArgumentException(
                "Nombre d'entrées (" + inputs.length + ") ne correspond pas au nombre de connexions (" +
                inputConnections.size() + ")"
            );
        }

        double sum = bias;
        for (int i = 0; i < inputs.length; i++) {
            sum += inputs[i] * inputConnections.get(i).getWeight();
        }

        this.value = activationFunction.activate(sum);
        return this.value;
    }

    /**
     * Calcule la sortie du neurone sans connexions (pour la couche d'entrée)
     * @param input La valeur d'entrée
     * @return La valeur activée
     */
    public double calculateDirect(double input) {
        this.value = activationFunction.activate(input);
        return this.value;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }

    public double getDelta() {
        return delta;
    }

    public void setDelta(double delta) {
        this.delta = delta;
    }

    public double getBias() {
        return bias;
    }

    public void setBias(double bias) {
        this.bias = bias;
    }

    public double getBiasDelta() {
        return biasDelta;
    }

    public void setBiasDelta(double biasDelta) {
        this.biasDelta = biasDelta;
    }

    public List<Connection> getInputConnections() {
        return inputConnections;
    }

    public ActivationFunction getActivationFunction() {
        return activationFunction;
    }

    public int getIndex() {
        return index;
    }

    public void updateBias(double learningRate) {
        bias += learningRate * biasDelta;
        biasDelta = 0;
    }

    public void resetBias() {
        bias = Math.random() * 2 - 1;
    }

    @Override
    public String toString() {
        return String.format("Neuron[index=%d, value=%.4f, bias=%.4f, %s]",
            index, value, bias, activationFunction.getName());
    }
}

