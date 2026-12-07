package com.mycompany.newtonssecondlawmotioncalculator;
import org.joml.Vector2d;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * Unit Tests for Calculator Utility Class
 *
 * @author Enzo Savaris (2542066)
 */
public class CalculatorTest {
    @Test
    @DisplayName("assertEquals: (1, 1) -> equal")
    public void testJunitJupiter() {
        System.out.println("test");
        int expected = 1;
        int actual = 1;

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("calculateNetForceVector: ([(1, 2), (3, -4), (-0.5, 6)]) -> (3.5, 4.0)")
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
    @DisplayName("calculateNetForceVector: ([(0, 0), (0, 0)]) -> (0, 0)")
    void testCalculateNetForceVector2() {
        Vector2d actual = Calculator.calculateNetForceVector(Arrays.asList(
                new Vector2d(0, 0),
                new Vector2d(-0, -0)));
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetForceVector: ([(50, -50)]) -> (50, -50)")
    void testCalculateNetForceVector3() {
        Vector2d actual = Calculator.calculateNetForceVector(List.of(
                new Vector2d(50, -50)));
        Vector2d expected = new Vector2d(50, -50);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetForceVector: ([(MIN_VALUE, MAX_VALUE)]) -> (MIN_VALUE, MAX_VALUE)")
    void testCalculateNetForceVector4() {
        Vector2d actual = Calculator.calculateNetForceVector(List.of(
                new Vector2d(Integer.MIN_VALUE, Integer.MAX_VALUE)));
        Vector2d expected = new Vector2d(Integer.MIN_VALUE, Integer.MAX_VALUE);

        assertEquals(expected.x, actual.x, 0.01);
        assertEquals(expected.y, actual.y, 0.01);
    }

    @Test
    @DisplayName("calculateNetForceVector: ([]) -> (0, 0)")
    void testCalculateNetForceVector5() {
        Vector2d actual = Calculator.calculateNetForceVector(Collections.emptyList());
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetForceVector: ((2, -4), 5) -> (10, -20)")
    void testCalculateNetForceVector6() {
        Vector2d actual = Calculator.calculateNetForceVector(new Vector2d(2, -4), 5);
        Vector2d expected = new Vector2d(10, -20);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetForceVector: ((0, 0), 5) -> (0, 0)")
    void testCalculateNetForceVector7() {
        Vector2d actual = Calculator.calculateNetForceVector(new Vector2d(0, 0), 5);
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetForceVector: ((2, -4), 0) -> (0, -0.0)")
    void testCalculateNetForceVector8() {
        Vector2d actual = Calculator.calculateNetForceVector(new Vector2d(2, -4), 0);
        Vector2d expected = new Vector2d(0, -0.0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetAccelerationVector: ((MIN_VALUE, MAX_VALUE), 1) -> (MIN_VALUE, MAX_VALUE)")
    void testCalculateNetAccelerationVector() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(Integer.MIN_VALUE, Integer.MAX_VALUE), 1);
        Vector2d expected = new Vector2d(Integer.MIN_VALUE, Integer.MAX_VALUE);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetAccelerationVector: ((10, -20), 2) -> (5, -10)")
    void testCalculateNetAccelerationVector2() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(10, -20), 2);
        Vector2d expected = new Vector2d(5, -10);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetAccelerationVector: ((10, -20), 0) -> (Infinity, -Infinity)")
    void testCalculateNetAccelerationVector3() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(10, -20), 0);
        Vector2d expected = new Vector2d(Double.POSITIVE_INFINITY, Double.NEGATIVE_INFINITY);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetAccelerationVector: ((0, 0), 5) -> (0, 0)")
    void testCalculateNetAccelerationVector4() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(new Vector2d(0, 0), 5);
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetAccelerationVector: ([(1, 2), (3, -4), (-0.5, 6)]) -> (3.5, 4.0)")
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
    @DisplayName("calculateNetAccelerationVector: ([]) -> (0, 0)")
    void testCalculateNetAccelerationVector6() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(Collections.emptyList());
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("calculateNetAccelerationVector: ([(3, -4)]) -> (3, -4)")
    void testCalculateNetAccelerationVector7() {
        Vector2d actual = Calculator.calculateNetAccelerationVector(List.of(new Vector2d(3, -4)));
        Vector2d expected = new Vector2d(3, -4);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("convertToPixelLength: (2.5, (4, -8)) -> (10, -20)")
    void testConvertToPixelLength() {
        Vector2d actual = Calculator.convertToPixelLength(2.5, new Vector2d(4, -8));
        Vector2d expected = new Vector2d(10, -20);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("convertToPixelLength: (0, (4, -8)) -> (0, -0.0)")
    void testConvertToPixelLength2() {
        Vector2d actual = Calculator.convertToPixelLength(0, new Vector2d(4, -8));
        Vector2d expected = new Vector2d(0, -0.0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("convertToPixelLength: (2.5, (0, 0)) -> (0, 0)")
    void testConvertToPixelLength3() {
        Vector2d actual = Calculator.convertToPixelLength(2.5, new Vector2d(0, 0));
        Vector2d expected = new Vector2d(0, 0);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }

    @Test
    @DisplayName("convertToPixelLength: (-2.5, (4, -8)) -> (-10, 20)")
    void testConvertToPixelLength4() {
        Vector2d actual = Calculator.convertToPixelLength(-2.5, new Vector2d(4, -8));
        Vector2d expected = new Vector2d(-10, 20);

        assertEquals(expected.x, actual.x);
        assertEquals(expected.y, actual.y);
    }
}