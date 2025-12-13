package com.neuralnetwork.activation.adapter;

/**
 * Adapter Pattern - Ancienne interface de fonction d'activation
 * Simulant une ancienne bibliothèque avec une interface différente
 */
public interface LegacyActivationFunction {

    /**
     * Ancienne méthode d'activation avec nom différent
     * @param value La valeur d'entrée
     * @return La valeur activée
     */
    double apply(double value);

    /**
     * Ancienne méthode de dérivée avec nom différent
     * @param value La valeur
     * @return La dérivée
     */
    double diff(double value);
}

