package com.mycompany.newtonssecondlawmotioncalculator;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import org.joml.Vector2d;

import java.net.URL;
import java.util.ResourceBundle;

public class VectorHoverDetailsController implements Initializable {

    @FXML
    private VBox infoBox;

    @FXML
    private VBox rootHoverDetails;

    @FXML
    private Label vectorAngleLabel;

    @FXML
    private Label vectorComponentsLabel;

    @FXML
    private Label vectorMagnitudeLabel;

    @FXML
    private Label vectorORderInListLabel;

    @FXML
    private Label vectorTitleLabel;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        CalculatorController calculatorController = App.getCalculatorController();
        boolean isDark = calculatorController != null
                && calculatorController.getDarkModeToggleCheckBox() != null
                && calculatorController.getDarkModeToggleCheckBox().isSelected();
        setDarkMode(isDark);
    }

    /**
     * Switches the hover card stylesheet between dark and light and reapplies the css
     * @param darkMode {true} to apply dark stylesheet & {false} to apply light stylesheet
     */
    public void setDarkMode(boolean darkMode) {
        if (rootHoverDetails == null) {
            return;
        }
        String dark = getClass().getResource("/vector-hover-dark.css").toExternalForm();
        String light = getClass().getResource("/vector-hover-light.css").toExternalForm();
        rootHoverDetails.getStylesheets().removeAll(dark, light);
        if (darkMode) {
            rootHoverDetails.getStylesheets().add(dark);
        } else {
            rootHoverDetails.getStylesheets().add(light);
        }
        rootHoverDetails.applyCss();
    }

    /**
     * Shows the hover details in the calculator controller and updates its labels
     * @param visualVector The vector being hovered over.
     */
    public void show(VisualVector visualVector) {
        CalculatorController calculatorController = App.getCalculatorController();
        HBox calculatorControllerRoot = calculatorController.getRoot();

        // Update hover details visuals
        setDarkMode(calculatorController.getDarkModeToggleCheckBox().isSelected());
        updateDetails(visualVector);
        rootHoverDetails.autosize();

        // Add to calculator controller root
        if (!calculatorControllerRoot.getChildren().contains(this.rootHoverDetails)) {
            calculatorController.getRoot().getChildren().add(this.rootHoverDetails);
        }
    }

    /**
     * Hides the hover details by removing it from the calculator controller root's children
     */
    public void hide() {
        CalculatorController calculatorController = App.getCalculatorController();
        HBox calculatorControllerRoot = calculatorController.getRoot();

        calculatorControllerRoot.getChildren().remove(this.rootHoverDetails);
    }

    /**
     * Updates all labels on the hover card with data from the hovered vector.
     * @param visualVector The vector currently being hovered over with the users cursor
     */
    private void updateDetails(VisualVector visualVector) {
        if (visualVector == null) {
            System.out.println("visual vector is null");
            return;
        }

        Vector2d vector2d = visualVector.getVector();
        double x = vector2d.x();
        double y = vector2d.y();
        double magnitude = vector2d.length();

        System.out.printf("Vector Type: %s\n", visualVector.getVectorType().getName());
        System.out.printf("Order: %d\n", visualVector.getOrder());
        System.out.println(visualVector.getVector());

        // if not null put vector type as title, otherwise put placeholder text
        String title =  visualVector.getVectorType().getName();
        String vectorComponents = String.format("Vector Components: <%.2f, %.2f>", x, y);
        String vectorMagnitude = String.format("Vector Magnitude: %.2f", magnitude);

        System.out.println(title);
        System.out.println(vectorComponents);
        System.out.println(vectorMagnitude);

        vectorTitleLabel.setText(title);
        vectorComponentsLabel.setText(String.format("Vector Components: <%.2f, %.2f>", x, y));
        vectorMagnitudeLabel.setText(String.format("Vector Magnitude: %.2f", magnitude));

        System.out.println("// LABEL TEXT //");
        System.out.println(vectorTitleLabel.getText());
        System.out.println(vectorComponentsLabel.getText());
        System.out.println(vectorMagnitudeLabel.getText());


        if (magnitude == 0.0) {
            vectorAngleLabel.setText("Vector Angle: undefined");
        } else {
            double angleInDegrees = Math.toDegrees(Math.atan2(y, x));
            vectorAngleLabel.setText(String.format("Vector Angle: %.2f", angleInDegrees));
        }

        // if it's a force vector, we get the order
        if (visualVector.getVectorType() == VectorType.FORCE && visualVector.getOrder() > 0) {
            vectorORderInListLabel.setText("Order in Force Vector list: " + visualVector.getOrder());
        } else {
            vectorORderInListLabel.setText("Order in Force Vector list: N/A");
        }
    }
}