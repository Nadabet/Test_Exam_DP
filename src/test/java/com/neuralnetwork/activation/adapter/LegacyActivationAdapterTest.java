package com.neuralnetwork.activation.adapter;

import com.neuralnetwork.activation.ActivationFunction;
import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests unitaires pour l'Adapter Pattern
 */
public class LegacyActivationAdapterTest {

    private ActivationFunction tanhAdapter;
    private LegacyActivationFunction legacyTanh;

    @Before
    public void setUp() {
        legacyTanh = new LegacyTanhActivation();
        tanhAdapter = new LegacyActivationAdapter(legacyTanh, "Tanh");
    }

    @Test
    public void testAdapterActivation() {
        double result = tanhAdapter.activate(0);
        assertEquals(0, result, 0.01);

        double positive = tanhAdapter.activate(1);
        assertTrue(positive > 0 && positive < 1);

        double negative = tanhAdapter.activate(-1);
        assertTrue(negative < 0 && negative > -1);
    }

    @Test
    public void testAdapterDerivative() {
        double derivative = tanhAdapter.derivative(0);
        assertEquals(1.0, derivative, 0.01);
    }

    @Test
    public void testAdapterName() {
        String name = tanhAdapter.getName();
        assertTrue(name.contains("Tanh"));
        assertTrue(name.contains("Adapted"));
    }

    @Test
    public void testLegacyAndAdapterConsistency() {
        double input = 0.5;

        // Legacy way
        double legacyOutput = legacyTanh.apply(input);

        // Adapted way
        double adaptedOutput = tanhAdapter.activate(input);

        assertEquals(legacyOutput, adaptedOutput, 0.01);
    }
}

