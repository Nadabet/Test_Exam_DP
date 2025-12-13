package com.neuralnetwork.state;

import com.neuralnetwork.network.NeuralNetwork;

/**
 * État Trained - Le réseau a été entraîné et est prêt pour la prédiction
 */
public class TrainedState implements NetworkState {

    @Override
    public void nextState(NeuralNetwork network) {
        // Possibilité de retourner à l'entraînement
        network.setState(new TrainingState());
    }

    @Override
    public boolean canPredict() {
        return true;
    }

    @Override
    public boolean canTrain() {
        return true;
    }

    @Override
    public String getStateName() {
        return "TRAINED";
    }
}

