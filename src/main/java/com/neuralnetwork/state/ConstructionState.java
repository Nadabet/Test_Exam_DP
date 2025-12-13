package com.neuralnetwork.state;

import com.neuralnetwork.network.NeuralNetwork;

/**
 * État Construction - Le réseau est en phase de construction
 */
public class ConstructionState implements NetworkState {

    @Override
    public void nextState(NeuralNetwork network) {
        network.setState(new TrainingState());
    }

    @Override
    public boolean canPredict() {
        return false;
    }

    @Override
    public boolean canTrain() {
        return true;
    }

    @Override
    public String getStateName() {
        return "CONSTRUCTION";
    }
}

