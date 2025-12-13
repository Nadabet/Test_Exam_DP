package com.neuralnetwork.observer;

/**
 * Implémentation concrète - Dashboard Observer
 * Simule un tableau de bord affichant les informations du réseau
 */
public class DashboardObserver implements NetworkObserver {

    private final String name = "Dashboard";

    @Override
    public void onStateChanged(NetworkStateChangeEvent event) {
        System.out.println("[DASHBOARD] État du réseau changé: " + event.getPreviousState() +
                          " -> " + event.getNewState());
    }

    @Override
    public void onTrainingProgress(TrainingProgressEvent event) {
        System.out.printf("[DASHBOARD] Époque %d - Erreur: %.6f, Précision: %.4f%%%n",
            event.getEpoch(), event.getError(), event.getAccuracy() * 100);
    }

    @Override
    public String getObserverName() {
        return name;
    }
}

