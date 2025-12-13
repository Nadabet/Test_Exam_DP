package com.neuralnetwork.observer;

/**
 * Événement de changement d'état
 */
public class NetworkStateChangeEvent {

    private final String previousState;
    private final String newState;
    private final long timestamp;

    public NetworkStateChangeEvent(String previousState, String newState) {
        this.previousState = previousState;
        this.newState = newState;
        this.timestamp = System.currentTimeMillis();
    }

    public String getPreviousState() {
        return previousState;
    }

    public String getNewState() {
        return newState;
    }

    public long getTimestamp() {
        return timestamp;
    }

    @Override
    public String toString() {
        return String.format("StateChangeEvent[%s -> %s at %d]",
            previousState, newState, timestamp);
    }
}

