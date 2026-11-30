package com.mycompany.newtonssecondlawmotioncalculator;
import org.joml.Vector2d;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class CalculatorTest {
    @Test
    @DisplayName("testing if juni jupiter works")
    public void testJunitJupiter() {
        System.out.println("test");
        int expected = 1;
        int actual = 1;

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("testing calculateNetForceVector")
    void testCalculateNetForceVector() {
        Vector2d actual = Calculator.calculateNetForceVector(Arrays.asList(
                new Vector2d(1, 2),
                new Vector2d(3, -4),
                new Vector2d(-0.5, 6)));
        Vector2d expected = new Vector2d(3.5, 4.0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }
    @Test
    @DisplayName("testing calculateNetAccelerationVector")
    void testCalculateNetAccelerationVector() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(10, -20), 2);
        Vector2d expected = new Vector2d(5, -10);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing convertToPixelLength")
    void testConvertToPixelLength() {
        Vector2d actual = Calculator.convertToPixelLength(2.5, new Vector2d(4, -8));
        Vector2d expected = new Vector2d(10, -20);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }
}
