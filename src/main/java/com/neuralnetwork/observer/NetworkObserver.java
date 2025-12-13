package com.neuralnetwork.observer;

/**
 * Observer Pattern - Interface Observer pour observer les changements du réseau
 */
public interface NetworkObserver {

    /**
     * Appelé quand l'état du réseau change
     * @param event L'événement de changement d'état
     */
    void onStateChanged(NetworkStateChangeEvent event);

    /**
     * Appelé quand l'entraînement progresse
     * @param event L'événement de progression
     */
    void onTrainingProgress(TrainingProgressEvent event);

    /**
     * Récupère le nom de l'observateur
     */
    String getObserverName();
}

