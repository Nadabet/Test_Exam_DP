package com.neuralnetwork.activation;

/**
 * Fonction d'activation SoftMax (pour couche de sortie multi-classe)
 */
public class SoftmaxActivation implements ActivationFunction {

    @Override
    public double activate(double input) {
        // SoftMax est habituellement appliqué à tous les neurones d'une couche
        // Pour un neurone individuel, nous utilisons une approximation
        return 1.0 / (1.0 + Math.exp(-input));
    }

    @Override
    public double derivative(double output) {
        return output * (1.0 - output);
    }

    @Override
    public String getName() {
        return "Softmax";
    }
}

