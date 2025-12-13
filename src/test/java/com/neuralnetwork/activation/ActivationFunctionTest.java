package com.neuralnetwork.activation;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 * Tests unitaires pour les fonctions d'activation
 */
public class ActivationFunctionTest {

    private SigmoidActivation sigmoid;
    private ReluActivation relu;
    private IdentityActivation identity;

    @Before
    public void setUp() {
        sigmoid = new SigmoidActivation();
        relu = new ReluActivation();
        identity = new IdentityActivation();
    }

    @Test
    public void testSigmoidActivation() {
        double result = sigmoid.activate(0);
        assertEquals(0.5, result, 0.01);

        double positive = sigmoid.activate(2);
        assertTrue(positive > 0.5 && positive < 1);

        double negative = sigmoid.activate(-2);
        assertTrue(negative < 0.5 && negative > 0);
    }

    @Test
    public void testSigmoidDerivative() {
        double output = 0.5;
        double derivative = sigmoid.derivative(output);
        assertEquals(0.25, derivative, 0.01);
    }

    @Test
    public void testReluActivation() {
        double positive = relu.activate(5);
        assertEquals(5, positive, 0.01);

        double zero = relu.activate(0);
        assertEquals(0, zero, 0.01);

        double negative = relu.activate(-5);
        assertEquals(0, negative, 0.01);
    }

    @Test
    public void testReluDerivative() {
        double positiveDerivative = relu.derivative(5);
        assertEquals(1.0, positiveDerivative, 0.01);

        double zeroDerivative = relu.derivative(0);
        assertEquals(0, zeroDerivative, 0.01);
    }

    @Test
    public void testIdentityActivation() {
        double input = 3.5;
        double output = identity.activate(input);
        assertEquals(input, output, 0.01);
    }

    @Test
    public void testIdentityDerivative() {
        double derivative = identity.derivative(5);
        assertEquals(1.0, derivative, 0.01);
    }

    @Test
    public void testActivationFunctionNames() {
        assertEquals("Sigmoid", sigmoid.getName());
        assertEquals("ReLU", relu.getName());
        assertEquals("Identity", identity.getName());
    }
}

