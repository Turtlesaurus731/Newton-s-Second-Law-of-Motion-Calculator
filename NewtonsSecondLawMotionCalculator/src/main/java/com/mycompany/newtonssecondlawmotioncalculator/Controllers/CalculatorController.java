package com.mycompany.newtonssecondlawmotioncalculator.Controllers;

import java.io.IOException;
import java.net.URL;
import java.util.*;
import java.util.function.UnaryOperator;

import com.mycompany.newtonssecondlawmotioncalculator.*;
import com.mycompany.newtonssecondlawmotioncalculator.Enums.SolverType;
import com.mycompany.newtonssecondlawmotioncalculator.Enums.VectorType;
import com.mycompany.newtonssecondlawmotioncalculator.Systems.FreeBodyDiagram;
import com.mycompany.newtonssecondlawmotioncalculator.Systems.FreeBodyLogic;
import com.mycompany.newtonssecondlawmotioncalculator.Systems.ImportExportManager;
import com.mycompany.newtonssecondlawmotioncalculator.Systems.VisualVector;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.event.ActionEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.util.converter.DoubleStringConverter;
import lombok.Getter;
import org.joml.Vector2d;

/**
 * FXML Controller Class for the Calculator Scene
 *
 * @author Enzo Savaris (2542066), Daniel Haddadeen (2588731), Patrick Huy The Tran (2584955)
 */
@Getter
public class CalculatorController implements Initializable {

    @FXML
    private HBox root;
    @FXML
    private Pane output;
    @FXML
    private Label vectorListTitle;
    @FXML
    private ListView<VisualVector> vectorListView;
    @FXML
    private Label addVectorLabel;
    @FXML
    private Label vectorUnitLabel;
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
    private CheckBox netResultCheckBox;
    @FXML
    private Label massWarning;
    @FXML
    private Button infoButton;
    @FXML
    private Button exportBtn;
    @FXML
    private Button importBtn;
    @FXML
    private ComboBox<String> solveForComboBox;
    @FXML
    private CheckBox darkModeToggleCheckBox;
    @FXML
    private Group outputAxes;

    /**
     * Determines whether the "Show Net" checkbox is ticked.
     */
    public boolean netResultIsSelected;

    /**
     * Determines which SolverType is currently selected
     */
    public SolverType solverType = SolverType.NET_ACCELERATION;

    // Cached Controller References
    private VBox hoverDetailsRoot;
    private VectorHoverDetailsController hoverDetailsController;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Initialize hover details
        FXMLLoader hoverDetailsLoader = App.getFXMLLoader("vector_hover_details");

        // Initialize solver combo box
        solveForComboBox.getItems().addAll("Net Acceleration", "Net Force");
        solveForComboBox.setValue("Net Acceleration");

        try {
            hoverDetailsRoot = hoverDetailsLoader.load();
            hoverDetailsController = hoverDetailsLoader.getController();
            hoverDetailsRoot.setManaged(false);
            hoverDetailsRoot.setMouseTransparent(true);
        } catch(Exception e) {
            // ignored
        }

        // Detect changes in list view and re-render diagram
        vectorListView.getItems().addListener((ListChangeListener<? super VisualVector>) change -> {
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
            if (newText == null) {
                return;
            }

            try {
                double mass = !newText.isBlank() ? Double.parseDouble(newText) : 0.0;
                if (Double.isFinite(mass)) {
                    FreeBodyLogic.setMass(mass);
                    if (netResultIsSelected) {
                        FreeBodyDiagram.render();
                    }
                }
            } catch (NumberFormatException | IOException ignored) {
                // Ignore incomplete input such as "." or render error
            }
        });

        // Turn it on by default
        netResultCheckBox.setSelected(true);
        netResultIsSelected = netResultCheckBox.isSelected();

        // Update net acceleration selected
        netResultCheckBox.selectedProperty().addListener(ov->{
            netResultIsSelected = netResultCheckBox.isSelected();
            try {
                FreeBodyDiagram.render();
            } catch (IOException e) {
               //ignore
            }
        });
    }

    /**
     * The action handler for the "Add" button. This handler adds a corresponding vector (acceleration/force)
     * to the vector list view and the FreeBodyLogic class and updates the orders of all the current vectors.
     * @param actionEvent The action event
     * @throws IOException
     */
    @FXML
    private void onActionAddButton(ActionEvent actionEvent) throws IOException {
        String xString = xForceVectorTextField.getText();
        String yString = yForceVectorTextField.getText();

        // Coordinates default to 0
        double x = 0;
        double y = 0;

        // Try-catch each individual coordinate so 1 exception doesn't obstruct the other
        // coordinate from being loaded
        try { x = Double.parseDouble(xString); } catch (Exception e) {
            // Ignored
        } try { y = Double.parseDouble(yString); } catch (Exception e) {
            // Ignored
        }

        String uuid = UUID.randomUUID().toString();
        Vector2d vector = new Vector2d(x, y);

        VectorType vectorType = solverType == SolverType.NET_ACCELERATION ? VectorType.FORCE : VectorType.ACCELERATION;
        VisualVector visualVector = new VisualVector(uuid, vector, vectorType);

        switch (vectorType) {
            case FORCE -> FreeBodyLogic.setForceVector(uuid, visualVector.getVector());
            case ACCELERATION -> FreeBodyLogic.setAccelerationVector(uuid, visualVector.getVector());
        }

        FreeBodyLogic.getVisualVectors().put(visualVector.getUuid(), visualVector);

        vectorListView.getItems().add(visualVector);
        updateVectorOrders();
    }

    /**
     * The action handler for the "Remove" button. This handler removes the selected vector (acceleration/force)
     * from the vector list view and the FreeBodyLogic class and updates the orders of all the current vectors.
     * @param actionEvent The action event
     * @throws IOException
     */
    @FXML
    private void onActionRemoveButton(ActionEvent actionEvent) {
        int selectedIdx = vectorListView.getSelectionModel().getSelectedIndex();

        if (selectedIdx == -1) {
            return;
        }

        VisualVector selectedVisualVector = vectorListView.getItems().get(selectedIdx);

        // Remove all outside references to the visual vector
        FreeBodyLogic.getVisualVectors().remove(selectedVisualVector.getUuid());

        switch (selectedVisualVector.getVectorType()) {
            case FORCE -> FreeBodyLogic.removeForceVector(selectedVisualVector.getUuid());
            case ACCELERATION -> FreeBodyLogic.removeAccelerationVector(selectedVisualVector.getUuid());
        }

        // Remove the visual vector from the list view (and de-render it)
        vectorListView.getItems().remove(selectedVisualVector);
        updateVectorOrders();
    }

    /**
     * The action handler for the "Reset" button. This handler calls the existing "reset()" method which
     * is also called during other states like importing and changing solver type.
     * @param actionEvent The action event
     * @throws IOException
     */
    @FXML
    private void onActionResetButton(ActionEvent actionEvent) {
        reset();
    }

    /**
     * The action handler for the "Dark Mode Toggle" check box. This handler updates all UI components
     * to use dark-themed colors according to CSS files.
     * @param actionEvent The action event
     * @throws IOException
     */
    @FXML
    private void onActionDarkModeToggleCheckBox(ActionEvent actionEvent) {
        // Update the axes colors
        for (Node node : outputAxes.getChildren()) {
            Color color = (darkModeToggleCheckBox.isSelected()) ? Color.web("#dddddd") : Color.BLACK;

            if (node instanceof Line line) {
                line.setStroke(color);
            } else if (node instanceof Polygon polygon) {
                polygon.setFill(color);
            }
        }
        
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

    /**
     * The action handler for the "Info" button. This handler displays the information dialog.
     * @param actionEvent The action event
     */
    @FXML
    private void onActionInfoButton(ActionEvent actionEvent) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Information");
        alert.setHeaderText(null);

        try {
            HBox loadedInfoContent = FXMLLoader.load(getClass().getResource("/com/mycompany/newtonssecondlawmotioncalculator/information.fxml"));
            alert.getDialogPane().setExpandableContent(loadedInfoContent);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        alert.setContentText("This is the information about the project, press show details to see how every ui works");
        alert.showAndWait();
    }

    /**
     * The action handler for the "Solve For:" Combo Box. This handler displays switches the solver type
     * for the calculat between "Net Acceleration" and "Net Force".
     * @param actionEvent The action event
     * @throws IOException
     */
    @FXML
    private void onActionSolveForComboBox(ActionEvent actionEvent) {
        String selectedSolver = solveForComboBox.getValue();
        SolverType newSolverType = SolverType.fromName(selectedSolver);

        // Don't do anything if the selected solver is the same
        if (newSolverType == solverType) {
            return;
        }

        // Reset the entire diagram
        reset();
        solverType = newSolverType;

        // Update all the labels
        String vectorListText = String.format(
                "%s Vectors", solverType == SolverType.NET_ACCELERATION ? "Force" : "Acceleration"
        );
        String addVectorText = String.format(
                "Add %s Vector", solverType == SolverType.NET_ACCELERATION ? "Force" : "Acceleration"
                );
        String vectorUnitText = solverType == SolverType.NET_ACCELERATION ? "N" : "m/s^2";
        String netResultText = String.format("Show %s", solverType.getName());

        vectorListTitle.setText(vectorListText);
        addVectorLabel.setText(addVectorText);
        vectorUnitLabel.setText(vectorUnitText);
        netResultCheckBox.setText(netResultText);
    }

    /**
     * The action handler for the "Import" button. This handler calls on the ImportExportManager
     * to import a file.
     * @param actionEvent The action event
     * @throws IOException
     */
    @FXML
    private void onActionImportButton(ActionEvent actionEvent) {
        ImportExportManager.importFile();
    }

    /**
     * The action handler for the "Export" button. This handler calls on the ImportExportManager
     * to import a file.
     * @param actionEvent The action event
     * @throws IOException
     */
    @FXML
    private void onActionExportButton(ActionEvent actionEvent) {
        ImportExportManager.exportFile();
    }

    /**
     * Resets the calculator controller's diagram and calculations
     */
    public void reset() {
        for (VisualVector item : vectorListView.getItems()) {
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
        vectorListView.getItems().clear();
        FreeBodyDiagram.resetDiagram();
    }
    
    /**
     * Updates the visual vectors' order fields according to list view
     */  
    public void updateVectorOrders() {
        var vectors = vectorListView.getItems();
        for (int i = 0; i < vectors.size(); i++) {
            VisualVector visualVector = vectors.get(i);
            if (visualVector != null) {
                visualVector.setOrder(i + 1);
            }
        }

        vectorListView.refresh();
    }
}
