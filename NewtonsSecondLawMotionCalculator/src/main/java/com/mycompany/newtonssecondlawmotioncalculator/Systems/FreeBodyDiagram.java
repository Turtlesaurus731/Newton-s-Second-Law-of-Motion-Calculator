package com.mycompany.newtonssecondlawmotioncalculator.Systems;

import com.mycompany.newtonssecondlawmotioncalculator.App;
import com.mycompany.newtonssecondlawmotioncalculator.Controllers.CalculatorController;
import com.mycompany.newtonssecondlawmotioncalculator.Enums.SolverType;
import com.mycompany.newtonssecondlawmotioncalculator.Enums.VectorType;
import com.mycompany.newtonssecondlawmotioncalculator.Util.Calculator;
import com.mycompany.newtonssecondlawmotioncalculator.Util.Config;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import lombok.Getter;
import org.joml.Vector2d;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * FreeBodyDiagram Utility Class which handles rendering
 *
 * @author Daniel Haddadeen (2588731), Enzo Savaris (2542066)
 */
public class FreeBodyDiagram {
    private static CalculatorController calculatorController;
    private static Pane output;
    public static ObservableList<Pane> arrowNodes = FXCollections.observableList(new ArrayList<>());
    @Getter private static double unitPixelRatio;
    private static VisualVector netAccelerationVisualVector;
    private static VisualVector netForceVisualVector;
    @Getter private static VisualVector componentVectorX;
    @Getter private static VisualVector componentVectorY;

    private FreeBodyDiagram() {
        throw new Error("FreeBodyDiagram is a system container class. It cannot be instantiated");
    }

    /**
     * Initializes the FreeBodyDiagram renderer by creating and caching the following objects;
     * netAcceleration, netForce visual vectors and the xy component visual vectors
     * @throws IOException The IOException in case the arrow FXML didn't initialize properly.
     */
    public static void initialize() throws IOException {
        calculatorController = App.getCalculatorController();
        output = calculatorController.getOutput();

        netAccelerationVisualVector = new VisualVector(VectorType.NET_ACCELERATION);
        netForceVisualVector = new VisualVector(VectorType.NET_FORCE);

        componentVectorX = new VisualVector(VectorType.FORCE, Color.RED);
        componentVectorY = new VisualVector(VectorType.FORCE, Color.BLUE);

        componentVectorX.getArrowRoot().setOpacity(0.5);
        componentVectorY.getArrowRoot().setOpacity(0.5);
        componentVectorX.getArrowRoot().setMouseTransparent(true);
        componentVectorY.getArrowRoot().setMouseTransparent(true);
    }

    /**
     * Renders the arrow of the corresponding visual vector according to the unit-pixel ratio.
     * Moreover, this renders the net result vector depending on solver type if it is passed in.
     * @param visualVector The visual vector to render
     */
    public static void renderArrow(VisualVector visualVector) {
        // Determine if visual vector is the solved result vector
        SolverType solverType = calculatorController.getSolverType();

        VectorType solvedVectorType = (solverType == SolverType.NET_ACCELERATION)
                ? VectorType.NET_ACCELERATION
                : VectorType.NET_FORCE;
        boolean isSolvedVector = (visualVector.getVectorType() == solvedVectorType);

        // Recalculate the unit-pixel ratio depending on the solver type's inpu vectors
        unitPixelRatio = FreeBodyLogic.getUnitPixelRatio();

        if (unitPixelRatio <= 0 || (isSolvedVector && FreeBodyLogic.getMass() <= 0)) {
            output.getChildren().remove(visualVector.getArrowRoot());
            return;
        }

        Vector2d pixelVector = Calculator.convertToPixelLength(unitPixelRatio, visualVector.getVector());

        // If we are rendering the solved result vector then we use the cover ratio
        if (isSolvedVector) {
            double conversionScale = (solverType == SolverType.NET_ACCELERATION)
                    ? FreeBodyLogic.getMass() * Config.RENDERED_RESULT_VECTOR_RATIO
                    : Config.RENDERED_RESULT_VECTOR_RATIO / FreeBodyLogic.getMass();
            pixelVector.mul(conversionScale);
        }

        if (pixelVector.length() <= 0) {
            output.getChildren().remove(visualVector.getArrowRoot());
            return;
        }

        final double START_X = output.getLayoutX() + output.getWidth() / 2;
        final double START_Y = output.getLayoutY() + output.getHeight() / 2;

        visualVector.getArrowController().setPoints(
                START_X,
                START_X - pixelVector.x(),
                START_Y,
                START_Y - pixelVector.y()
        );

        Pane arrowNode = visualVector.getArrowRoot();
        arrowNodes.add(arrowNode);
        output.getChildren().add(arrowNode);
    }

    /**
     * Renders all the force vectors, net force vector, net acceleration vector
     * @throws IOException The IOException in case arrow is not properly initialized.
     */
    public static void render() throws IOException {
        resetDiagram();

        List<VisualVector> visualVectors = new ArrayList<>(FreeBodyLogic.getVisualVectors().values());

        // Avoids drawing net force arrow and net acceleration arrow if there is nothing
        if (visualVectors.isEmpty()) {
            return;
        }

        // Determine input vector type
        SolverType solverType = calculatorController.getSolverType();
        VectorType inputVectorType = (solverType == SolverType.NET_ACCELERATION)
                ? VectorType.FORCE
                : VectorType.ACCELERATION;

        // Draw all input vectors for the active solver mode
        for (VisualVector visualVector : visualVectors) {
            if (visualVector.getVectorType() != inputVectorType) {
                continue;
            }

            renderArrow(visualVector);
        }

        // Sync net force & net acceleration visual vectors with FreeBodyLogic
        updateNetVectors();

        // Render the summed net input vector and the solved net result if toggled on
        if (solverType == SolverType.NET_ACCELERATION) {
            renderArrow(netForceVisualVector);
            if (calculatorController.netResultIsSelected) {
                renderArrow(netAccelerationVisualVector);
            }
        } else {
            renderArrow(netAccelerationVisualVector);
            if (calculatorController.netResultIsSelected) {
                renderArrow(netForceVisualVector);
            }
        }

        // Show warning text if mass is not inputted or inputted badly
        if (FreeBodyLogic.getMass() <= 0 && calculatorController.isNetResultIsSelected()) {
            calculatorController.getMassWarning().setOpacity(1);
        } else {
            calculatorController.getMassWarning().setOpacity(0);
        }
    }

    /**
     * Updates and syncs the inner physics vectors of netForceVisualVector and netAccelerationVisualVector
     * with FreeBodyLogic's current netForceVector and netAccelerationVector.
     */
    public static void updateNetVectors() {
        Vector2d netForce = FreeBodyLogic.getNetForceVector();
        Vector2d netAccel = FreeBodyLogic.getNetAccelerationVector();

        netForceVisualVector.setVector(netForce != null ? netForce : new Vector2d());
        netAccelerationVisualVector.setVector(netAccel != null ? netAccel : new Vector2d());
    }

    /**
     * Clears all the vector arrows from the diagram and removes them from list cache
     */
    public static void resetDiagram() {
        for (Pane arrowNode : arrowNodes) {
            output.getChildren().remove(arrowNode);
        }

        arrowNodes.clear();
        updateNetVectors();
    }
}
