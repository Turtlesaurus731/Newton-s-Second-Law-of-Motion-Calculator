package com.mycompany.newtonssecondlawmotioncalculator.Systems;

import com.mycompany.newtonssecondlawmotioncalculator.App;
import com.mycompany.newtonssecondlawmotioncalculator.Enums.SolverType;
import com.mycompany.newtonssecondlawmotioncalculator.Util.Calculator;
import lombok.Getter;
import org.joml.Vector2d;

import java.util.*;

/**
 * FreeBodyLogic container and utility class that does calculations and stores values
 *
 * @author Daniel Haddadeen (2588731)
 */
public class FreeBodyLogic {
    @Getter private static Map<String, VisualVector> visualVectors = new HashMap<>();
    @Getter private static Map<String, Vector2d> forceVectors = new HashMap<>();
    @Getter private static Map<String, Vector2d> accelerationVectors = new HashMap<>();
    @Getter private static Vector2d netForceVector;
    @Getter private static Vector2d netAccelerationVector;
    @Getter private static double mass;
    @Getter private static double unitPixelRatio;

    private FreeBodyLogic() throws Error {
        throw new Error("FreeBodyLogic is a system container class. It cannot be instantiated");
    }

    /**
     * Returns all the force vectors including net force,
     * used for the computation of the newton-pixel ratio.
     * @return The list containing all the force vectors including the net force
     */
    public static List<Vector2d> getTotalForceVectors() {
        List<Vector2d> totalForceVectors = new ArrayList<>(getForceVectors().values());
        totalForceVectors.add(netForceVector);
        return totalForceVectors;
    }

    /**
     * Returns all the acceleration vectors including net acceleration,
     * used for the computation of the pixel ratio when solving for net force.
     * @return The list containing all the acceleration vectors including net acceleration
     */
    public static List<Vector2d> getTotalAccelerationVectors() {
        List<Vector2d> totalAccelerationVectors = new ArrayList<>(getAccelerationVectors().values());
        totalAccelerationVectors.add(netAccelerationVector);
        return totalAccelerationVectors;
    }

    /**
     * Sets the force vector and updates net force vector and net acceleration vector where possible
     * @param uuid The UUID of the force vector
     * @param forceVector The force vector to add
     */
    public static void setForceVector(String uuid, Vector2d forceVector) {
        forceVectors.put(uuid, forceVector);
        updateValues();
    }

    /**
     * Removes the force vector and updates net force vector and net acceleration vector where possible
     * @param uuid The UUID of the force vector
     */
    public static void removeForceVector(String uuid) {
        forceVectors.remove(uuid);
        updateValues();
    }

    /**
     * Sets the acceleration vector and updates net force vector and net acceleration vector where possible
     * @param uuid The UUID of the acceleration vector
     * @param forceVector The acceleration vector to add
     */
    public static void setAccelerationVector(String uuid, Vector2d forceVector) {
        accelerationVectors.put(uuid, forceVector);
        updateValues();
    }

    /**
     * Removes the acceleration vector and updates net force vector and net acceleration vector where possible
     * @param uuid The UUID of the acceleration vector
     */
    public static void removeAccelerationVector(String uuid) {
        accelerationVectors.remove(uuid);
        updateValues();
    }

    /**
     * Updates the values of netForceVector, newtonPixelRatio and netAccelerationVector
     */
    public static void updateValues() {
        SolverType solverType = App.getCalculatorController().getSolverType();

        if (solverType == SolverType.NET_ACCELERATION) {
            List<Vector2d> forceVectorsList = new ArrayList<>(forceVectors.values());
            netForceVector = Calculator.calculateNetForceVector(forceVectorsList);
            unitPixelRatio = Calculator.calculateUnitToPixelRatio(getTotalForceVectors());
            netAccelerationVector = (mass > 0)
                    ? Calculator.calculateNetAccelerationVector(netForceVector, mass)
                    : null;
        } else {
            List<Vector2d> accelerationVectorsList = new ArrayList<>(accelerationVectors.values());
            netAccelerationVector = Calculator.calculateNetAccelerationVector(accelerationVectorsList);
            unitPixelRatio = Calculator.calculateUnitToPixelRatio(getTotalAccelerationVectors());
            netForceVector = (mass > 0)
                    ? Calculator.calculateNetForceVector(netAccelerationVector, mass)
                    : null;
        }

        FreeBodyDiagram.updateNetVectors();
    }

    /**
     * Sets the mass and updates the solved net vector where possible
     * @param massToCalculate The mass in kilograms
     */
    public static void setMass(double massToCalculate) {
        mass = (massToCalculate > 0) ? massToCalculate : 0;
        SolverType solverType = App.getCalculatorController().getSolverType();

        // Update net acceleration or net force depending on solver type
        if (solverType == SolverType.NET_ACCELERATION) {
            netAccelerationVector = (mass > 0 && netForceVector != null)
                    ? Calculator.calculateNetAccelerationVector(netForceVector, mass)
                    : null;
        } else {
            netForceVector = (mass > 0 && netAccelerationVector != null)
                    ? Calculator.calculateNetForceVector(netAccelerationVector, mass)
                    : null;
        }

        FreeBodyDiagram.updateNetVectors();
    }

    /**
     * Resets all the FreeBodyLogic's values back to default
     */
    public static void reset() {
        accelerationVectors.clear();
        forceVectors.clear();
        visualVectors.clear();
        netForceVector = null;
        netAccelerationVector = null;
        mass = 0;
        unitPixelRatio = 0;
        FreeBodyDiagram.updateNetVectors();
    }
}
