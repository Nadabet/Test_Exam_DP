package com.neuralnetwork.demo;

import com.neuralnetwork.activation.SigmoidActivation;
import com.neuralnetwork.activation.ReluActivation;
import com.neuralnetwork.activation.adapter.LegacyActivationAdapter;
import com.neuralnetwork.activation.adapter.LegacyTanhActivation;
import com.neuralnetwork.network.NeuralNetwork;
import com.neuralnetwork.network.Layer;
import com.neuralnetwork.observer.DashboardObserver;
import com.neuralnetwork.observer.LoggerObserver;

/**
 * Classe de démonstration du réseau de neurones
 * Montre l'utilisation de tous les design patterns
 */
public class NeuralNetworkDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Démonstration du Réseau de Neurones");
        System.out.println("avec Design Patterns");
        System.out.println("========================================\n");

        // Créer le réseau
        NeuralNetwork network = new NeuralNetwork(0.5);

        // Ajouter les observateurs (Observer Pattern)
        DashboardObserver dashboard = new DashboardObserver();
        LoggerObserver logger = new LoggerObserver();
        network.addObserver(dashboard);
        network.addObserver(logger);

        System.out.println("[DEMO] État initial: " + network.getState().getStateName());
        System.out.println("[DEMO] Observateurs ajoutés: " + network.getObservers().size());

        // Créer les couches
        System.out.println("\n--- Construction du réseau (Strategy Pattern pour l'activation) ---");

        // Couche d'entrée (2 neurones)
        Layer inputLayer = new Layer(2, Layer.LayerType.INPUT, new SigmoidActivation());
        network.addLayer(inputLayer);
        System.out.println("[DEMO] Couche d'entrée ajoutée: " + inputLayer);

        // Couche cachée (4 neurones avec ReLU)
        Layer hiddenLayer = new Layer(4, Layer.LayerType.HIDDEN, new ReluActivation());
        network.addLayer(hiddenLayer);
        System.out.println("[DEMO] Couche cachée ajoutée: " + hiddenLayer);

        // Couche de sortie (1 neurone avec Sigmoid)
        Layer outputLayer = new Layer(1, Layer.LayerType.OUTPUT, new SigmoidActivation());
        network.addLayer(outputLayer);
        System.out.println("[DEMO] Couche de sortie ajoutée: " + outputLayer);

        System.out.println("[DEMO] Réseau créé: " + network);

        // Démonstration de l'Adapter Pattern
        System.out.println("\n--- Adapter Pattern (Fonction d'activation legacy) ---");
        LegacyTanhActivation legacyTanh = new LegacyTanhActivation();
        LegacyActivationAdapter tanhAdapter = new LegacyActivationAdapter(legacyTanh, "Tanh");
        System.out.println("[DEMO] Ancienne fonction Tanh adaptée: " + tanhAdapter.getName());
        System.out.println("[DEMO] Activation de 0.5: " + tanhAdapter.activate(0.5));

        // Démonstration du State Pattern et Transitions d'état
        System.out.println("\n--- State Pattern (Transitions d'état) ---");
        System.out.println("[DEMO] État actuel: " + network.getState().getStateName());
        System.out.println("[DEMO] Peut entraîner: " + network.getState().canTrain());
        System.out.println("[DEMO] Peut prédire: " + network.getState().canPredict());

        // Données d'entraînement XOR
        System.out.println("\n--- Entraînement du réseau ---");
        double[][] inputs = {
            {0, 0},
            {0, 1},
            {1, 0},
            {1, 1}
        };

        double[][] targets = {
            {0},
            {1},
            {1},
            {0}
        };

        System.out.println("[DEMO] Données XOR préparées");
        System.out.println("[DEMO] Nombre d'exemples: " + inputs.length);
        System.out.println("[DEMO] Taille d'entrée: " + inputs[0].length);
        System.out.println("[DEMO] Taille de sortie: " + targets[0].length);

        // Passer à l'état TRAINING avant d'entraîner
        network.getState().nextState(network);
        System.out.println("[DEMO] État changé vers: " + network.getState().getStateName());

        // Entraîner le réseau
        try {
            network.train(inputs, targets, 50);
        } catch (Exception e) {
            System.out.println("[ERREUR] Pendant l'entraînement: " + e.getMessage());
        }

        System.out.println("[DEMO] État après entraînement: " + network.getState().getStateName());

        // Passer à l'état Trained pour pouvoir prédire
        if (network.getState().getStateName().equals("TRAINING")) {
            network.getState().nextState(network);
            System.out.println("[DEMO] État changé vers: " + network.getState().getStateName());
        }

        // Test de prédiction
        System.out.println("\n--- Tests de prédiction ---");
        testPrediction(network, new double[]{0, 0}, "XOR(0,0)");
        testPrediction(network, new double[]{0, 1}, "XOR(0,1)");
        testPrediction(network, new double[]{1, 0}, "XOR(1,0)");
        testPrediction(network, new double[]{1, 1}, "XOR(1,1)");

        System.out.println("\n========================================");
        System.out.println("Démonstration terminée");
        System.out.println("========================================");
    }

    private static void testPrediction(NeuralNetwork network, double[] input, String label) {
        try {
            double[] output = network.predict(input);
            System.out.printf("[PREDICTION] %s = [%.4f]%n", label, output[0]);
        } catch (Exception e) {
            System.out.println("[ERREUR] Prédiction: " + e.getMessage());
        }
    }
}

