package com.mycompany.newtonssecondlawmotioncalculator;
import org.joml.Vector2d;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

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
    @DisplayName("testing calculateNetForceVector with 2 <0,0> vectors")
    void testCalculateNetForceVector2() {
        Vector2d actual = Calculator.calculateNetForceVector(Arrays.asList(
                new Vector2d(0, 0),
                new Vector2d(-0, -0)));
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetForceVector with only 1 vector")
    void testCalculateNetForceVector3() {
        Vector2d actual = Calculator.calculateNetForceVector(List.of(
                new Vector2d(50, -50)));
        Vector2d expected = new Vector2d(50, -50);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetForceVector with large/small numbers")
    void testCalculateNetForceVector4() {
        Vector2d actual = Calculator.calculateNetForceVector(List.of(
                new Vector2d(Integer.MIN_VALUE, Integer.MAX_VALUE)));
        Vector2d expected = new Vector2d(Integer.MIN_VALUE, Integer.MAX_VALUE);

        assertEquals(expected.x, actual.x, 0.01);
        assertEquals(expected.y, actual.y, 0.01);
    }

    @Test
    @DisplayName("testing calculateNetForceVector with an empty list")
    void testCalculateNetForceVector5() {
        Vector2d actual = Calculator.calculateNetForceVector(Collections.emptyList());
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetForceVector using acceleration vector")
    void testCalculateNetForceVector6() {
        Vector2d actual = Calculator.calculateNetForceVector(new Vector2d(2, -4), 5);
        Vector2d expected = new Vector2d(10, -20);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetForceVector empty vector")
    void testCalculateNetForceVector7() {
        Vector2d actual = Calculator.calculateNetForceVector(new Vector2d(0, 0), 5);
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetForceVector 0 mass")
    void testCalculateNetForceVector8() {
        Vector2d actual = Calculator.calculateNetForceVector(new Vector2d(2, -4), 0);
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetAccelerationVector with large/small numbers")
    void testCalculateNetAccelerationVector() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(Integer.MIN_VALUE, Integer.MAX_VALUE), 1);
        Vector2d expected = new Vector2d(Integer.MIN_VALUE, Integer.MAX_VALUE);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetAccelerationVector")
    void testCalculateNetAccelerationVector2() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(10, -20), 2);
        Vector2d expected = new Vector2d(5, -10);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetAccelerationVectorZeroMass")
    void testCalculateNetAccelerationVector3() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(10, -20), 0);
        Vector2d expected = new Vector2d(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetAccelerationVector zero vector")
    void testCalculateNetAccelerationVector4() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(0, 0), 5);
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetAccelerationVector with multiple vectors")
    void testCalculateNetAccelerationVector5() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(Arrays.asList(
                new Vector2d(1, 2),
                new Vector2d(3, -4),
                new Vector2d(-0.5, 6)));
        Vector2d expected = new Vector2d(3.5, 4.0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetAccelerationVector with an empty list")
    void testCalculateNetAccelerationVector6() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(Collections.emptyList());
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing calculateNetAccelerationVector with a single vector")
    void testCalculateNetAccelerationVector7() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(List.of(new Vector2d(3, -4)));
        Vector2d expected = new Vector2d(3, -4);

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

    @Test
    @DisplayName("testing convertToPixelLength with a zero ratio")
    void testConvertToPixelLength2() {
        Vector2d actual = Calculator.convertToPixelLength(0, new Vector2d(4, -8));
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing convertToPixelLength with a zero vector")
    void testConvertToPixelLength3() {
        Vector2d actual = Calculator.convertToPixelLength(2.5, new Vector2d(0, 0));
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("testing convertToPixelLength with negative ratio")
    void testConvertToPixelLength4() {
        Vector2d actual = Calculator.convertToPixelLength(-2.5, new Vector2d(4, -8));
        Vector2d expected = new Vector2d(-10, 20);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }
}
