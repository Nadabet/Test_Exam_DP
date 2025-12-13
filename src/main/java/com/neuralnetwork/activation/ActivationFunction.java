package com.neuralnetwork.activation;

/**
 * Strategy Pattern - Interface pour les fonctions d'activation
 * Permet l'interchangeabilité des différentes fonctions d'activation
 */
public interface ActivationFunction {

    /**
     * Applique la fonction d'activation
     * @param input La valeur d'entrée
     * @return La valeur activée
     */
    double activate(double input);

    /**
     * Calcule la dérivée de la fonction d'activation
     * @param output La sortie de la fonction
     * @return La dérivée
     */
    double derivative(double output);

    /**
     * Retourne le nom de la fonction
     * @return Le nom
     */
    String getName();
}

