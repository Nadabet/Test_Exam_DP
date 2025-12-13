package com.neuralnetwork.state;

import com.neuralnetwork.network.NeuralNetwork;

/**
 * State Pattern - Interface pour les différents états du réseau
 */
public interface NetworkState {

    /**
     * Transition vers l'état suivant
     */
    void nextState(NeuralNetwork network);

    /**
     * Vérifie si le réseau peut prédire dans cet état
     */
    boolean canPredict();

    /**
     * Vérifie si le réseau peut être entraîné dans cet état
     */
    boolean canTrain();

    /**
     * Retourne le nom de l'état
     */
    String getStateName();
}

