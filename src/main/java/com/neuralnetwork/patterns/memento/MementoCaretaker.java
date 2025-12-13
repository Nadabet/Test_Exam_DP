package com.neuralnetwork.patterns.memento;

import java.util.ArrayList;
import java.util.List;

/**
 * Memento Caretaker - Gère la sauvegarde et la restauration des états
 */
public class MementoCaretaker {

    private final List<NetworkMemento> mementos = new ArrayList<>();
    private final int maxSnapshots;

    public MementoCaretaker() {
        this(10); // Par défaut, conserver 10 snapshots
    }

    public MementoCaretaker(int maxSnapshots) {
        this.maxSnapshots = maxSnapshots;
    }

    /**
     * Sauvegarde un memento
     */
    public void save(NetworkMemento memento) {
        mementos.add(memento);

        // Supprimer le plus ancien si dépassement
        if (mementos.size() > maxSnapshots) {
            mementos.remove(0);
        }
    }

    /**
     * Récupère le dernier memento
     */
    public NetworkMemento getLatest() {
        if (mementos.isEmpty()) {
            return null;
        }
        return mementos.get(mementos.size() - 1);
    }

    /**
     * Récupère un memento à un index donné
     */
    public NetworkMemento getMementoAtIndex(int index) {
        if (index < 0 || index >= mementos.size()) {
            return null;
        }
        return mementos.get(index);
    }

    /**
     * Récupère la taille de l'historique
     */
    public int getSize() {
        return mementos.size();
    }

    /**
     * Vide l'historique
     */
    public void clear() {
        mementos.clear();
    }

    /**
     * Affiche l'historique
     */
    public void printHistory() {
        System.out.println("[MEMENTO HISTORY]");
        for (int i = 0; i < mementos.size(); i++) {
            System.out.println("  [" + i + "] " + mementos.get(i));
        }
    }
}

