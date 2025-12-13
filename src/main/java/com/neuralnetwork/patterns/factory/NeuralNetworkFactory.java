package com.neuralnetwork.patterns.factory;

import com.neuralnetwork.activation.SigmoidActivation;
import com.neuralnetwork.activation.ReluActivation;
import com.neuralnetwork.network.NeuralNetwork;
import com.neuralnetwork.network.Layer;

/**
 * Factory Pattern - Création de réseaux pré-configurés
 * Simplifie la création de configurations courantes
 */
public class NeuralNetworkFactory {

    /**
     * Crée un réseau préconfigué pour résoudre le problème XOR
     * @return Un réseau entraîné pour XOR
     */
    public static NeuralNetwork createXORNetwork() {
        NeuralNetwork network = new NeuralNetwork(0.5);

        Layer inputLayer = new Layer(2, Layer.LayerType.INPUT, new SigmoidActivation());
        Layer hiddenLayer = new Layer(4, Layer.LayerType.HIDDEN, new ReluActivation());
        Layer outputLayer = new Layer(1, Layer.LayerType.OUTPUT, new SigmoidActivation());

        network.addLayer(inputLayer);
        network.addLayer(hiddenLayer);
        network.addLayer(outputLayer);

        return network;
    }

    /**
     * Crée un réseau pour la classification binaire
     * @param inputSize Nombre de features
     * @param learningRate Taux d'apprentissage
     * @return Un réseau de classification
     */
    public static NeuralNetwork createBinaryClassifier(int inputSize, double learningRate) {
        NeuralNetwork network = new NeuralNetwork(learningRate);

        Layer inputLayer = new Layer(inputSize, Layer.LayerType.INPUT, new SigmoidActivation());
        Layer hiddenLayer = new Layer(Math.max(8, inputSize * 2), Layer.LayerType.HIDDEN, new ReluActivation());
        Layer outputLayer = new Layer(1, Layer.LayerType.OUTPUT, new SigmoidActivation());

        network.addLayer(inputLayer);
        network.addLayer(hiddenLayer);
        network.addLayer(outputLayer);

        return network;
    }

    /**
     * Crée un réseau pour la classification multi-classe
     * @param inputSize Nombre de features
     * @param outputSize Nombre de classes
     * @param learningRate Taux d'apprentissage
     * @return Un réseau de classification multi-classe
     */
    public static NeuralNetwork createMultiClassClassifier(int inputSize, int outputSize, double learningRate) {
        NeuralNetwork network = new NeuralNetwork(learningRate);

        Layer inputLayer = new Layer(inputSize, Layer.LayerType.INPUT, new SigmoidActivation());
        Layer hiddenLayer1 = new Layer(Math.max(16, inputSize * 3), Layer.LayerType.HIDDEN, new ReluActivation());
        Layer hiddenLayer2 = new Layer(Math.max(8, inputSize * 2), Layer.LayerType.HIDDEN, new ReluActivation());
        Layer outputLayer = new Layer(outputSize, Layer.LayerType.OUTPUT, new SigmoidActivation());

        network.addLayer(inputLayer);
        network.addLayer(hiddenLayer1);
        network.addLayer(hiddenLayer2);
        network.addLayer(outputLayer);

        return network;
    }

    /**
     * Crée un réseau simple pour la régression
     * @param inputSize Nombre de features
     * @param learningRate Taux d'apprentissage
     * @return Un réseau de régression
     */
    public static NeuralNetwork createRegressionNetwork(int inputSize, double learningRate) {
        NeuralNetwork network = new NeuralNetwork(learningRate);

        Layer inputLayer = new Layer(inputSize, Layer.LayerType.INPUT, new SigmoidActivation());
        Layer hiddenLayer = new Layer(Math.max(8, inputSize * 2), Layer.LayerType.HIDDEN, new ReluActivation());
        Layer outputLayer = new Layer(1, Layer.LayerType.OUTPUT, new SigmoidActivation());

        network.addLayer(inputLayer);
        network.addLayer(hiddenLayer);
        network.addLayer(outputLayer);

        return network;
    }
}

