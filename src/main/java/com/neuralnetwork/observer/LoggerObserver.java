package com.neuralnetwork.observer;

/**
 * Implémentation concrète - Logger Observer
 * Journalise les événements du réseau
 */
public class LoggerObserver implements NetworkObserver {

    private final String name = "Logger";

    @Override
    public void onStateChanged(NetworkStateChangeEvent event) {
        System.out.println("[LOGGER] " + event);
    }

    @Override
    public void onTrainingProgress(TrainingProgressEvent event) {
        System.out.println("[LOGGER] " + event);
    }

    @Override
    public String getObserverName() {
        return name;
    }
}

