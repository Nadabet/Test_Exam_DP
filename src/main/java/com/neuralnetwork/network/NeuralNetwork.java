package com.neuralnetwork.network;

import com.neuralnetwork.activation.ActivationFunction;
import com.neuralnetwork.observer.NetworkObserver;
import com.neuralnetwork.observer.NetworkStateChangeEvent;
import com.neuralnetwork.observer.TrainingProgressEvent;
import com.neuralnetwork.state.ConstructionState;
import com.neuralnetwork.state.NetworkState;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe principale - Réseau de neurones artificiels
 * Gère la construction, l'entraînement et la prédiction
 */
public class NeuralNetwork implements Serializable {

    private static final long serialVersionUID = 1L;

    private final List<Layer> layers;
    private final List<NetworkObserver> observers;
    private NetworkState state;
    private double learningRate;

    /**
     * Construit un réseau de neurones vide
     * @param learningRate Le taux d'apprentissage
     */
    public NeuralNetwork(double learningRate) {
        this.layers = new ArrayList<>();
        this.observers = new ArrayList<>();
        this.learningRate = learningRate;
        this.state = new ConstructionState();
    }

    /**
     * Ajoute une couche au réseau
     * @param layer La couche à ajouter
     */
    public void addLayer(Layer layer) {
        if (!state.canTrain()) {
            throw new IllegalStateException("Impossible d'ajouter une couche dans l'état: " + state.getStateName());
        }

        if (!layers.isEmpty()) {
            // Connecter à la couche précédente
            layer.connectToPreviousLayer(layers.get(layers.size() - 1));
        }

        layers.add(layer);
    }

    /**
     * Ajoute un observateur au réseau
     * @param observer L'observateur à ajouter
     */
    public void addObserver(NetworkObserver observer) {
        observers.add(observer);
    }

    /**
     * Retire un observateur du réseau
     * @param observer L'observateur à retirer
     */
    public void removeObserver(NetworkObserver observer) {
        observers.remove(observer);
    }

    /**
     * Change l'état du réseau et notifie les observateurs
     * @param newState Le nouvel état
     */
    public void setState(NetworkState newState) {
        String oldStateName = this.state.getStateName();
        this.state = newState;
        notifyStateChange(oldStateName, newState.getStateName());
    }

    /**
     * Prédiction - Forward Pass
     * Traite les données à travers toutes les couches
     * @param input Les données d'entrée
     * @return Les prédictions de sortie
     */
    public double[] predict(double[] input) {
        if (!state.canPredict()) {
            throw new IllegalStateException(
                "Le réseau ne peut pas prédire dans l'état: " + state.getStateName()
            );
        }

        if (input.length != layers.get(0).getSize()) {
            throw new IllegalArgumentException(
                "Dimension d'entrée (" + input.length + ") ne correspond pas " +
                "à la taille de la couche d'entrée (" + layers.get(0).getSize() + ")"
            );
        }

        double[] output = input;

        // Traiter à travers chaque couche
        for (Layer layer : layers) {
            output = layer.process(output);
        }

        return output;
    }

    /**
     * Entraînement du réseau avec backpropagation
     * @param inputs Les données d'entraînement
     * @param targets Les résultats attendus
     * @param epochs Le nombre d'itérations
     */
    public void train(double[][] inputs, double[][] targets, int epochs) {
        if (!state.canTrain()) {
            throw new IllegalStateException(
                "Le réseau ne peut pas être entraîné dans l'état: " + state.getStateName()
            );
        }

        if (inputs.length == 0 || targets.length == 0) {
            throw new IllegalArgumentException("Les données d'entraînement ne peuvent pas être vides");
        }

        if (inputs.length != targets.length) {
            throw new IllegalArgumentException(
                "Le nombre d'entrées (" + inputs.length +
                ") ne correspond pas au nombre de cibles (" + targets.length + ")"
            );
        }

        for (int epoch = 0; epoch < epochs; epoch++) {
            double totalError = 0;
            double correctPredictions = 0;

            for (int i = 0; i < inputs.length; i++) {
                // Forward pass
                double[] output = predict(inputs[i]);

                // Calcul de l'erreur
                double[] error = new double[output.length];
                for (int j = 0; j < output.length; j++) {
                    error[j] = targets[i][j] - output[j];
                    totalError += error[j] * error[j];
                }

                // Vérifier la prédiction correcte (pour la classification)
                if (isCorrectPrediction(output, targets[i])) {
                    correctPredictions++;
                }

                // Backward pass (backpropagation)
                backpropagate(error);
            }

            // Mettre à jour les poids
            updateWeights();

            // Calculer les métriques
            double meanSquaredError = totalError / inputs.length;
            double accuracy = correctPredictions / inputs.length;

            // Notifier les observateurs
            if (epoch % Math.max(1, epochs / 10) == 0 || epoch == epochs - 1) {
                notifyTrainingProgress(epoch, meanSquaredError, accuracy);
            }
        }

        // Transition vers l'état Trained
        state.nextState(this);
    }

    /**
     * Backpropagation - Calcul des gradients
     * @param outputError L'erreur à la sortie
     */
    private void backpropagate(double[] outputError) {
        // Commencer à partir de la couche de sortie
        Layer outputLayer = layers.get(layers.size() - 1);
        List<Neuron> outputNeurons = outputLayer.getNeurons();

        // Calculer les deltas pour la couche de sortie
        for (int i = 0; i < outputNeurons.size(); i++) {
            Neuron neuron = outputNeurons.get(i);
            double derivative = neuron.getActivationFunction().derivative(neuron.getValue());
            double delta = outputError[i] * derivative;
            neuron.setDelta(delta);
        }

        // Backpropagate à travers les couches cachées
        for (int layerIndex = layers.size() - 2; layerIndex >= 1; layerIndex--) {
            Layer currentLayer = layers.get(layerIndex);
            Layer nextLayer = layers.get(layerIndex + 1);

            List<Neuron> currentNeurons = currentLayer.getNeurons();
            List<Neuron> nextNeurons = nextLayer.getNeurons();

            for (int i = 0; i < currentNeurons.size(); i++) {
                Neuron neuron = currentNeurons.get(i);
                double delta = 0;

                // Somme les erreurs venant de la couche suivante
                for (Neuron nextNeuron : nextNeurons) {
                    List<Connection> connections = nextNeuron.getInputConnections();
                    if (i < connections.size()) {
                        delta += connections.get(i).getWeight() * nextNeuron.getDelta();
                    }
                }

                double derivative = neuron.getActivationFunction().derivative(neuron.getValue());
                delta *= derivative;
                neuron.setDelta(delta);
            }
        }

        // Calculer les gradients des poids et biais
        for (int layerIndex = 1; layerIndex < layers.size(); layerIndex++) {
            Layer currentLayer = layers.get(layerIndex);
            Layer previousLayer = layers.get(layerIndex - 1);

            List<Neuron> previousNeurons = previousLayer.getNeurons();

            for (Neuron neuron : currentLayer.getNeurons()) {
                for (int i = 0; i < neuron.getInputConnections().size(); i++) {
                    Connection conn = neuron.getInputConnections().get(i);
                    double weightDelta = neuron.getDelta() * previousNeurons.get(i).getValue();
                    conn.setWeightDelta(conn.getWeightDelta() + weightDelta);
                }
                neuron.setBiasDelta(neuron.getBiasDelta() + neuron.getDelta());
            }
        }
    }

    /**
     * Met à jour les poids du réseau
     */
    private void updateWeights() {
        for (int layerIndex = 1; layerIndex < layers.size(); layerIndex++) {
            Layer layer = layers.get(layerIndex);
            for (Neuron neuron : layer.getNeurons()) {
                for (Connection conn : neuron.getInputConnections()) {
                    conn.updateWeight(learningRate);
                }
                neuron.updateBias(learningRate);
            }
        }
    }

    /**
     * Vérifie si la prédiction est correcte (pour la classification)
     * @param output La sortie du réseau
     * @param target La cible attendue
     * @return True si correct, False sinon
     */
    private boolean isCorrectPrediction(double[] output, double[] target) {
        if (output.length == 1) {
            // Régression binaire
            return Math.round(output[0]) == Math.round(target[0]);
        } else {
            // Classification multi-classe - Argmax
            int predictedClass = getArgMax(output);
            int targetClass = getArgMax(target);
            return predictedClass == targetClass;
        }
    }

    /**
     * Retourne l'index du maximum
     * @param values Le tableau de valeurs
     * @return L'index du maximum
     */
    private int getArgMax(double[] values) {
        int maxIndex = 0;
        for (int i = 1; i < values.length; i++) {
            if (values[i] > values[maxIndex]) {
                maxIndex = i;
            }
        }
        return maxIndex;
    }

    /**
     * Notifie les observateurs d'un changement d'état
     */
    private void notifyStateChange(String oldState, String newState) {
        NetworkStateChangeEvent event = new NetworkStateChangeEvent(oldState, newState);
        for (NetworkObserver observer : observers) {
            observer.onStateChanged(event);
        }
    }

    /**
     * Notifie les observateurs de la progression d'entraînement
     */
    private void notifyTrainingProgress(int epoch, double error, double accuracy) {
        TrainingProgressEvent event = new TrainingProgressEvent(epoch, error, accuracy);
        for (NetworkObserver observer : observers) {
            observer.onTrainingProgress(event);
        }
    }

    public List<Layer> getLayers() {
        return layers;
    }

    public NetworkState getState() {
        return state;
    }

    public double getLearningRate() {
        return learningRate;
    }

    public void setLearningRate(double learningRate) {
        this.learningRate = learningRate;
    }

    public List<NetworkObserver> getObservers() {
        return observers;
    }

    public int getInputSize() {
        return layers.isEmpty() ? 0 : layers.get(0).getSize();
    }

    public int getOutputSize() {
        return layers.isEmpty() ? 0 : layers.get(layers.size() - 1).getSize();
    }

    @Override
    public String toString() {
        return String.format("NeuralNetwork[state=%s, layers=%d, input=%d, output=%d, learningRate=%.4f]",
            state.getStateName(), layers.size(), getInputSize(), getOutputSize(), learningRate);
    }
}

