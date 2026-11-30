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
}
