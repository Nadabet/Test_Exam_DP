package com.neuralnetwork.network;

import com.neuralnetwork.activation.SigmoidActivation;
import com.neuralnetwork.observer.DashboardObserver;
import com.neuralnetwork.observer.LoggerObserver;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests unitaires pour le réseau de neurones
 */
public class NeuralNetworkTest {

    private NeuralNetwork network;

    @Before
    public void setUp() {
        network = new NeuralNetwork(0.1);
    }

    @Test
    public void testNetworkCreation() {
        assertNotNull(network);
        assertEquals(0.1, network.getLearningRate(), 0.01);
    }

    @Test
    public void testAddLayer() {
        Layer inputLayer = new Layer(2, Layer.LayerType.INPUT, new SigmoidActivation());
        network.addLayer(inputLayer);

        assertEquals(1, network.getLayers().size());
        assertEquals(2, network.getInputSize());
    }

    @Test
    public void testAddObserver() {
        DashboardObserver observer = new DashboardObserver();
        network.addObserver(observer);

        assertEquals(1, network.getObservers().size());
    }

    @Test
    public void testNetworkWithMultipleLayers() {
        Layer inputLayer = new Layer(2, Layer.LayerType.INPUT, new SigmoidActivation());
        Layer hiddenLayer = new Layer(3, Layer.LayerType.HIDDEN, new SigmoidActivation());
        Layer outputLayer = new Layer(1, Layer.LayerType.OUTPUT, new SigmoidActivation());

        network.addLayer(inputLayer);
        network.addLayer(hiddenLayer);
        network.addLayer(outputLayer);

        assertEquals(3, network.getLayers().size());
        assertEquals(2, network.getInputSize());
        assertEquals(1, network.getOutputSize());
    }

    @Test
    public void testStateTransition() {
        assertEquals("CONSTRUCTION", network.getState().getStateName());

        Layer inputLayer = new Layer(2, Layer.LayerType.INPUT, new SigmoidActivation());
        network.addLayer(inputLayer);

        network.getState().nextState(network);
        assertEquals("TRAINING", network.getState().getStateName());
    }

    @Test
    public void testMultipleObservers() {
        DashboardObserver dashboard = new DashboardObserver();
        LoggerObserver logger = new LoggerObserver();

        network.addObserver(dashboard);
        network.addObserver(logger);

        assertEquals(2, network.getObservers().size());
    }
}

