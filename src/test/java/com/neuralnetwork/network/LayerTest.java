package com.neuralnetwork.network;

import com.neuralnetwork.activation.SigmoidActivation;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests unitaires pour la couche de neurones
 */
public class LayerTest {

    private Layer inputLayer;
    private Layer hiddenLayer;

    @Before
    public void setUp() {
        inputLayer = new Layer(3, Layer.LayerType.INPUT, new SigmoidActivation());
        hiddenLayer = new Layer(2, Layer.LayerType.HIDDEN, new SigmoidActivation());
    }

    @Test
    public void testLayerCreation() {
        assertNotNull(inputLayer);
        assertEquals(3, inputLayer.getSize());
        assertEquals(Layer.LayerType.INPUT, inputLayer.getLayerType());
    }

    @Test
    public void testNeuronCount() {
        assertEquals(3, inputLayer.getNeurons().size());
        assertEquals(2, hiddenLayer.getNeurons().size());
    }

    @Test
    public void testLayerConnection() {
        hiddenLayer.connectToPreviousLayer(inputLayer);

        for (Neuron neuron : hiddenLayer.getNeurons()) {
            assertEquals(3, neuron.getInputConnections().size());
        }
    }

    @Test
    public void testLayerProcessing() {
        double[] inputs = {0.5, 0.3, 0.7};
        double[] outputs = inputLayer.process(inputs);

        assertEquals(3, outputs.length);
        assertEquals(0.5, outputs[0], 0.01);
        assertEquals(0.3, outputs[1], 0.01);
        assertEquals(0.7, outputs[2], 0.01);
    }

    @Test
    public void testInputLayerUsesIdentity() {
        double[] inputs = {1.0, -1.0, 0.5};
        double[] outputs = inputLayer.process(inputs);

        for (int i = 0; i < inputs.length; i++) {
            assertEquals(inputs[i], outputs[i], 0.01);
        }
    }
}

