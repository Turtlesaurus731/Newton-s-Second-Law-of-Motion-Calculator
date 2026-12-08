package com.mycompany.newtonssecondlawmotioncalculator.Util;

import com.mycompany.newtonssecondlawmotioncalculator.App;
import com.mycompany.newtonssecondlawmotioncalculator.Controllers.CalculatorController;
import org.joml.Vector2d;

import java.util.List;

/**
 * Calculator Utility Class
 *
 * @author Daniel Haddadeen (2588731)
 */
public class Calculator {
    private Calculator() {
        throw new Error("Calculator is a utility class. It cannot be instantiated");
    }

    /**
     * Calculates the net force vector given a multitude of force vectors
     * @param forceVectors The force vectors in Newtons
     * @return The net force vector in Newtons
     */
    public static Vector2d calculateNetForceVector(List<Vector2d> forceVectors) {
        return calculateNetVector(forceVectors);
    }

    /**
     * Calculates the net force vector given a net acceleration vector and the mass. [ F = ma ]
     * @param netAccelerationVector The net acceleration vector in m/s^2
     * @param mass The mass in kilograms
     * @return The net force vector in Newtons
     */
    public static Vector2d calculateNetForceVector(Vector2d netAccelerationVector, double mass) {
        return new Vector2d(netAccelerationVector).mul(mass);
    }

    /**
     * Calculates the net acceleration vector given a bunch of acceleration vectors
     * @param accelerationVectors The acceleration vectors in m/s^2
     * @return The net acceleration vector in m/s^2
     */
    public static Vector2d calculateNetAccelerationVector(List<Vector2d> accelerationVectors) {
        return calculateNetVector(accelerationVectors);
    }

    /**
     * Calculates the net acceleration vector given a net force vector and the mass. [ a = F / m ]
     * @param netForceVector The net force vector in Newtons
     * @param mass The mass in kilograms
     * @return The net acceleration vector in m/s^2
     */
    public static Vector2d calculateNetAccelerationVector(Vector2d netForceVector, double mass) {
        return new Vector2d(netForceVector).div(mass);
    }

    /**
     * Calculates the resultant net vector given a list of vectors
     * @param vectors The list of vectors to find the net vector of
     * @return The net vector
     */
    private static Vector2d calculateNetVector(List<Vector2d> vectors) {
        Vector2d netVector = new Vector2d();
        vectors.forEach(netVector::add);
        return netVector;
    }

    /**
     * Calculates the Unit-Pixel ratio for the input vector lines
     * @param totalInputVectors The input vectors that will be rendered in canvas
     * @return The Newton-Pixel ratio that fits all the force vectors in the canvas
     */
    public static double calculateUnitToPixelRatio(List<Vector2d> totalInputVectors) {
        if (totalInputVectors == null || totalInputVectors.isEmpty()) {
            return -1;
        }

        CalculatorController calculatorController = App.getCalculatorController();

        final double CANVAS_SIZE_X = calculatorController.getOutput().getWidth();
        final double HALF_SIZE  = CANVAS_SIZE_X / 2;
        final double PIXEL_LENGTH_BASE = HALF_SIZE * Config.MAX_VECTOR_COVERAGE;

        double maxLength = 0;

        for (Vector2d forceVector : totalInputVectors) {
            if (forceVector != null && forceVector.length() > maxLength) {
                maxLength = forceVector.length();
            }
        }

        // Invalid ratio
        if (maxLength <= 0) {
            return -1;
        }

        return PIXEL_LENGTH_BASE / maxLength;
    }

    /**
     * Converts an input vector's coordinates from its corresponding unit to Pixels
     * @param unitToPixelRatio The Unit-Pixel ratio
     * @param inputVector The input vector to convert (force or acceleration)
     * @return A separate copy of the force vector with its coordinates converted to pixels
     */
    public static Vector2d convertToPixelLength(double unitToPixelRatio, Vector2d inputVector) {
        return new Vector2d(inputVector).mul(unitToPixelRatio);
    }
}
