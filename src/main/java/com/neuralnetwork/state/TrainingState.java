package com.neuralnetwork.state;

import com.neuralnetwork.network.NeuralNetwork;

/**
 * État Training - Le réseau est en phase d'entraînement
 */
public class TrainingState implements NetworkState {

    @Override
    public void nextState(NeuralNetwork network) {
        network.setState(new TrainedState());
    }

    @Override
    public boolean canPredict() {
        return true;  // Permettre la prédiction pendant l'entraînement (forward pass)
    }

    @Override
    public boolean canTrain() {
        return true;
    }

    @Override
    public String getStateName() {
        return "TRAINING";
    }
}

