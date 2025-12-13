package com.neuralnetwork.network;

import java.io.Serializable;

/**
 * Classe représentant une connexion entre deux neurones
 * Contient le poids et gère les mises à jour
 */
public class Connection implements Serializable {

    private static final long serialVersionUID = 1L;

    private double weight;
    private final double initialWeight;
    private double weightDelta;

    /**
     * Construit une connexion avec un poids aléatoire
     */
    public Connection() {
        this.weight = Math.random() * 2 - 1; // Poids entre -1 et 1
        this.initialWeight = this.weight;
        this.weightDelta = 0;
    }

    /**
     * Construit une connexion avec un poids spécifié
     * @param weight Le poids initial
     */
    public Connection(double weight) {
        this.weight = weight;
        this.initialWeight = weight;
        this.weightDelta = 0;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public double getWeightDelta() {
        return weightDelta;
    }

    public void setWeightDelta(double weightDelta) {
        this.weightDelta = weightDelta;
    }

    public void updateWeight(double learningRate) {
        weight += learningRate * weightDelta;
        weightDelta = 0;
    }

    public void resetWeight() {
        this.weight = initialWeight;
    }

    @Override
    public String toString() {
        return String.format("Connection[weight=%.4f]", weight);
    }
}

