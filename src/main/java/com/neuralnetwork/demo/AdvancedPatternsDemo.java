package com.neuralnetwork.demo;

import com.neuralnetwork.activation.SigmoidActivation;
import com.neuralnetwork.activation.ReluActivation;
import com.neuralnetwork.network.NeuralNetwork;
import com.neuralnetwork.observer.DashboardObserver;
import com.neuralnetwork.observer.LoggerObserver;
import com.neuralnetwork.patterns.builder.NeuralNetworkBuilder;
import com.neuralnetwork.patterns.factory.NeuralNetworkFactory;
import com.neuralnetwork.patterns.decorator.ClippingDecorator;
import com.neuralnetwork.patterns.decorator.MonitoringDecorator;

/**
 * Démonstration des patterns supplémentaires
 * Factory, Builder, Decorator
 */
public class AdvancedPatternsDemo {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("Démonstration des Patterns Supplémentaires");
        System.out.println("========================================\n");

        // 1. Factory Pattern
        demonstrateFactoryPattern();

        // 2. Builder Pattern
        demonstrateBuilderPattern();

        // 3. Decorator Pattern
        demonstrateDecoratorPattern();
    }

    /**
     * Démontre l'utilisation du Factory Pattern
     */
    private static void demonstrateFactoryPattern() {
        System.out.println("--- Factory Pattern ---\n");

        // Créer un réseau XOR préconfigué
        System.out.println("[FACTORY] Création d'un réseau XOR...");
        NeuralNetwork xorNetwork = NeuralNetworkFactory.createXORNetwork();
        System.out.println("[FACTORY] " + xorNetwork);

        // Créer un classifieur binaire
        System.out.println("\n[FACTORY] Création d'un classifieur binaire...");
        NeuralNetwork binaryClassifier = NeuralNetworkFactory.createBinaryClassifier(5, 0.1);
        System.out.println("[FACTORY] " + binaryClassifier);
        System.out.println("[FACTORY] Entrées: " + binaryClassifier.getInputSize());
        System.out.println("[FACTORY] Sorties: " + binaryClassifier.getOutputSize());

        // Créer un classifieur multi-classe
        System.out.println("\n[FACTORY] Création d'un classifieur multi-classe (10 classes)...");
        NeuralNetwork multiClassifier = NeuralNetworkFactory.createMultiClassClassifier(20, 10, 0.1);
        System.out.println("[FACTORY] " + multiClassifier);
        System.out.println("[FACTORY] Entrées: " + multiClassifier.getInputSize());
        System.out.println("[FACTORY] Sorties: " + multiClassifier.getOutputSize());

        // Créer un réseau de régression
        System.out.println("\n[FACTORY] Création d'un réseau de régression...");
        NeuralNetwork regressionNetwork = NeuralNetworkFactory.createRegressionNetwork(3, 0.01);
        System.out.println("[FACTORY] " + regressionNetwork);

        System.out.println();
    }

    /**
     * Démontre l'utilisation du Builder Pattern
     */
    private static void demonstrateBuilderPattern() {
        System.out.println("--- Builder Pattern ---\n");

        System.out.println("[BUILDER] Construction fluide d'un réseau...");

        NeuralNetwork network = new NeuralNetworkBuilder()
            .withLearningRate(0.5)
            .addInputLayer(3)
            .addHiddenLayer(8, new ReluActivation())
            .addHiddenLayer(4, new SigmoidActivation())
            .addOutputLayer(2, new SigmoidActivation())
            .addObserver(new DashboardObserver())
            .addObserver(new LoggerObserver())
            .build();

        System.out.println("[BUILDER] Réseau construit avec succès!");
        System.out.println("[BUILDER] " + network);
        System.out.println("[BUILDER] Couches: " + network.getLayers().size());
        System.out.println("[BUILDER] Observateurs: " + network.getObservers().size());

        System.out.println();
    }

    /**
     * Démontre l'utilisation du Decorator Pattern
     */
    private static void demonstrateDecoratorPattern() {
        System.out.println("--- Decorator Pattern ---\n");

        // Décorateur de clipping
        System.out.println("[DECORATOR] Création d'une fonction d'activation clippée...");
        ClippingDecorator clipped = new ClippingDecorator(new SigmoidActivation(), 0.1, 0.9);

        double result1 = clipped.activate(0);
        double result2 = clipped.activate(10); // Devrait être clipped à 0.9
        double result3 = clipped.activate(-10); // Devrait être clipped à 0.1

        System.out.println("[DECORATOR] activate(0) = " + result1);
        System.out.println("[DECORATOR] activate(10) = " + result2 + " (clipped)");
        System.out.println("[DECORATOR] activate(-10) = " + result3 + " (clipped)");
        System.out.println("[DECORATOR] Nom: " + clipped.getName());

        // Décorateur de monitoring
        System.out.println("\n[DECORATOR] Création d'une fonction d'activation avec monitoring...");
        MonitoringDecorator monitored = new MonitoringDecorator(new ReluActivation());

        // Simuler plusieurs appels
        for (int i = -5; i <= 5; i++) {
            monitored.activate(i);
        }

        System.out.println("[DECORATOR] Nom: " + monitored.getName());
        System.out.println("[DECORATOR] Appels: " + monitored.getCallCount());
        System.out.println("[DECORATOR] Min: " + monitored.getMinValue());
        System.out.println("[DECORATOR] Max: " + monitored.getMaxValue());
        monitored.printStatistics();

        // Décorateurs en chaîne
        System.out.println("\n[DECORATOR] Combinaison de décorateurs...");
        MonitoringDecorator chainedMonitored = new MonitoringDecorator(
            new ClippingDecorator(new SigmoidActivation(), 0.2, 0.8)
        );

        for (int i = -3; i <= 3; i++) {
            chainedMonitored.activate(i);
        }

        chainedMonitored.printStatistics();

        System.out.println();
    }
}

