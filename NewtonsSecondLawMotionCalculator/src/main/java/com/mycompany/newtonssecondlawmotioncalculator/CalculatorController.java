/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.newtonssecondlawmotioncalculator;

import java.io.IOException;
import java.net.URL;
import java.util.*;
import java.util.function.UnaryOperator;

import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.event.ActionEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.util.converter.DoubleStringConverter;
import lombok.Getter;
import org.joml.Vector2d;

import javax.swing.*;

/**
 * FXML Controller class
 *
 * @author HP
 */
@Getter
public class CalculatorController implements Initializable {

    @FXML
    private HBox root;
    @FXML
    private Pane output;
    @FXML
    private ListView<VisualVector> forceVectorListView;
    @FXML
    private TextField xForceVectorTextField;
    @FXML
    private TextField yForceVectorTextField;
    @FXML
    private Button addButton;
    @FXML
    private Button removeButton;
    @FXML
    private Button resetButton;
    @FXML
    private TextField massTextField;
    @FXML
    private CheckBox netAccelerationCheckBox;
    @FXML
    private Button infoButton;
    @FXML
    private Button exportBtn;
    @FXML
    private Button importBtn;
    @FXML
    private ComboBox<String> solveForComboBox;

    //Temporary before enzo fix on his end
    @FXML
    @Getter private CheckBox darkModeToggleCheckBox;

    public boolean netAccelerationIsSelected;

    @Getter private VBox hoverDetailsRoot;
    @Getter private VectorHoverDetailsController hoverDetailsController;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Initialize hover details
        FXMLLoader hoverDetailsLoader = App.getFXMLLoader("vector_hover_details");

        // Add options to combo box
        solveForComboBox.getItems().addAll("Net Force", "Net Acceleration");
        
        try {
            hoverDetailsRoot = hoverDetailsLoader.load();
            hoverDetailsController = hoverDetailsLoader.getController();
            hoverDetailsRoot.setManaged(false);
            hoverDetailsRoot.setMouseTransparent(true);
        } catch(Exception e) {
            // ignored
        }

        // Detect changes in list view and re-render diagram
        forceVectorListView.getItems().addListener((ListChangeListener<? super VisualVector>) change -> {
            try {
                FreeBodyDiagram.render();
            } catch (Exception e) {
                // Ignored;
            }
        });

        for (Pane arrowNode: FreeBodyDiagram.arrowNodes) {
            for (Node arrowShape: arrowNode.getChildren()) {
                arrowShape.setOnMouseEntered(mouseEvent -> {});
            }

        }

        // Filter user input for number fields
        UnaryOperator<TextFormatter.Change> vectorFilter = change -> {
            String newText = change.getControlNewText();
            
            if (newText.matches("-?\\d*\\.?\\d*")) {
                return change;
            }
            
            return null;
        };

        UnaryOperator<TextFormatter.Change> massFilter = change -> {
            String newText = change.getControlNewText();

            if (newText.matches("\\d*\\.?\\d*")) {
                return change;
            }

            return null;
        };

        // Set text formatters
        xForceVectorTextField.setTextFormatter(new TextFormatter<Double>(new DoubleStringConverter(), null, vectorFilter));
        yForceVectorTextField.setTextFormatter(new TextFormatter<Double>(new DoubleStringConverter(), null, vectorFilter));
        massTextField.setTextFormatter(new TextFormatter<Double>(new DoubleStringConverter(), null, massFilter));

        // Update mass value only when text is a valid double
        massTextField.textProperty().addListener((obs, oldText, newText) -> {
            if (newText == null || newText.isBlank()) {
                return;
            }

            try {
                double mass = Double.parseDouble(newText);
                if (Double.isFinite(mass)) {
                    FreeBodyLogic.setMass(mass);
                    if (netAccelerationIsSelected) {
                        FreeBodyDiagram.render();
                    }
                }
            } catch (NumberFormatException | IOException ignored) {
                // Ignore incomplete input such as "." or render error
            }
        });

        // Update net acceleration selected
        netAccelerationCheckBox.selectedProperty().addListener(ov->{
            netAccelerationIsSelected = netAccelerationCheckBox.isSelected();
            try {
                FreeBodyDiagram.render();
            } catch (IOException e) {
               //ignore
            }
        });
    }

    @FXML
    private void onActionAddButton(ActionEvent actionEvent) throws IOException {
        String xString = xForceVectorTextField.getText();
        String yString = yForceVectorTextField.getText();

        double x = Double.valueOf(xString);
        double y = Double.valueOf(yString);

        String uuid = UUID.randomUUID().toString();
        Vector2d vector = new Vector2d(x, y);

        VisualVector visualVector = new VisualVector(uuid, vector, VectorType.FORCE);

        FreeBodyLogic.getVisualVectors().put(visualVector.getUuid(), visualVector);
        FreeBodyLogic.setForceVector(uuid, visualVector.getVector());

        forceVectorListView.getItems().add(visualVector);
        updateForceVectorOrders();
    }

    @FXML
    private void onActionRemoveButton(ActionEvent actionEvent) {
        int selectedIdx = forceVectorListView.getSelectionModel().getSelectedIndex();

        if (selectedIdx == -1) {
            return;
        }

        VisualVector selectedVisualVector = forceVectorListView.getItems().get(selectedIdx);

        // Remove all outside references to the visual vector
        FreeBodyLogic.getVisualVectors().remove(selectedVisualVector.getUuid());
        FreeBodyLogic.removeForceVector(selectedVisualVector.getUuid());

        // Remove the visual vector from the list view (and de-render it)
        forceVectorListView.getItems().remove(selectedVisualVector);
        updateForceVectorOrders();
    }

    @FXML
    private void onActionResetButton(ActionEvent actionEvent) {
        reset();
    }

    @FXML
    private void onActionNetAccelerationCheckBox(ActionEvent actionEvent) {
        // TODO
    }

    @FXML
    private void onActionDarkModeToggleCheckBox(ActionEvent actionEvent) {
        if (darkModeToggleCheckBox.isSelected()) {
            if (!root.getStylesheets().contains(getClass().getResource("/dark-theme.css").toExternalForm())) {
                root.getStylesheets().add(getClass().getResource("/dark-theme.css").toExternalForm());
            }
        } else {
            root.getStylesheets().remove(getClass().getResource("/dark-theme.css").toExternalForm());
        }
        if (hoverDetailsController != null) {
            hoverDetailsController.setDarkMode(darkModeToggleCheckBox.isSelected());
        }
    }

    @FXML
    public void onActionInfoButton(ActionEvent actionEvent) {
        Image image = new Image("/InformationImage01.png");
        ImageView icon = new ImageView(image);

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("INFO");
        alert.setHeaderText(null);

        try {
            HBox loadedInfoContent = FXMLLoader.load(getClass().getResource("information.fxml"));
            alert.getDialogPane().setExpandableContent(loadedInfoContent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

//        alert.setGraphic(icon);
        alert.setContentText("This is the information about the project, press show details to see how every ui works");
        alert.showAndWait();
    }

    @FXML
    private void onActionImportButton(ActionEvent actionEvent) {
        ImportExportManager.importFile();
    }

    @FXML
    private void onActionExportButton(ActionEvent actionEvent) {
        ImportExportManager.exportFile();
    }
  
    @FXML
    private void onActionSolveForComboBox(ActionEvent event) {
    }
  
    /**
     * Resets the calculator controller's diagram and calculations
     */
    public void reset() {
        for (VisualVector item : forceVectorListView.getItems()) {
            if (item != null) {
                item.setOrder(0);
            }
        }

        // Clear text fields
        xForceVectorTextField.clear();
        yForceVectorTextField.clear();
        massTextField.clear();

        // Clear data & calculations
        FreeBodyLogic.reset();
        forceVectorListView.getItems().clear();
        FreeBodyDiagram.resetDiagram();
    }
    
    /**
     * Updates the visual vectors' order fields according to list view
     */  
    private void updateForceVectorOrders() {
        var forceVectors = forceVectorListView.getItems();
        for (int i = 0; i < forceVectors.size(); i++) {
            VisualVector visualVector = forceVectors.get(i);
            if (visualVector != null) {
                visualVector.setOrder(i + 1);
            }
        }
    }
}
