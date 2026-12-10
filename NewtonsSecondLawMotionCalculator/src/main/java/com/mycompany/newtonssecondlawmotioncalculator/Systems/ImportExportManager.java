package com.mycompany.newtonssecondlawmotioncalculator.Systems;

import com.mycompany.newtonssecondlawmotioncalculator.App;
import com.mycompany.newtonssecondlawmotioncalculator.Controllers.CalculatorController;
import com.mycompany.newtonssecondlawmotioncalculator.Enums.SolverType;
import com.mycompany.newtonssecondlawmotioncalculator.Enums.VectorType;
import javafx.scene.control.ListView;
import javafx.stage.FileChooser;
import org.joml.Vector2d;

import java.io.*;
import java.util.*;

/**
 * ImportExporterManager utility class
 *
 * @author Daniel Haddadeen (2588731)
 */
public class ImportExportManager {
    private static CalculatorController calculatorController;

    private ImportExportManager() {
        throw new Error("ImportExportManager is a utility system class. It cannot be instantiated");
    }

    /**
     * Initializes the ImportExportManager and
     * cache the CalculatorController reference
     */
    public static void initialize() {
        calculatorController = App.getCalculatorController();
    }

    /**
     * Imports the selected calculations .csv file into the calculator
     */
    public static void importFile() {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a file to import");
        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Physics Calculations Data", "*.csv"));

        File selectedFile = fileChooser.showOpenDialog(App.getStage());

        // Don't do anything if we cant find file
        if (selectedFile == null) {
            return;
        }

        // Reset existing diagram & calculations
        calculatorController.reset();

        try (FileReader fileReader = new FileReader(selectedFile)) {
            BufferedReader bufferedReader = new BufferedReader(fileReader);

            String line = bufferedReader.readLine();
            int currentLine = 0;

            while (line != null) {
                System.out.println(line);

                DataType lineDataType = null;

                // Identify which type of line data type it is
                for (DataType dataType : DataType.values()) {
                    if (dataType.lineIdx == currentLine) {
                        lineDataType = dataType;
                    }
                }

                if (lineDataType == null) {
                    break;
                }

                switch (lineDataType) {
                    case OPTIONS -> readOptions(line);
                    case VECTOR -> readVector(line);
                    default -> {}
                }

                // Read next
                line = bufferedReader.readLine();
                currentLine += 1;
            }

        } catch (Exception e) {
            // Ignored
        }
    }

    /**
     * Exports the calculations in the calculator to the computer as a .csv file
     */
    public static void exportFile() {
        FileChooser fileSaver = new FileChooser();
        fileSaver.setTitle("Select a location to export the file");
        fileSaver.getExtensionFilters().add(new FileChooser.ExtensionFilter("Physics Calculations Data", "*.csv"));

        File file = fileSaver.showSaveDialog(App.getStage());

        if (file == null) {
            return;
        }

        try (FileWriter fileWriter = new FileWriter(file)) {
            StringBuilder data = new StringBuilder();

            exportOptions(data);
            exportVector(data);

            fileWriter.write(data.toString());
        } catch (Exception e) {
            // Ignored
        }
    }

    /**
     * Creates a StringBuilder object out of the exported vectors
     * @param lineString The line string as a StringBuilder object
     */
    private static void exportVector(StringBuilder lineString) {
        List<VisualVector> vectorsList = calculatorController.getVectorListView().getItems();

        for (int i = 0; i < vectorsList.size(); i++) {
            VisualVector visualVector = vectorsList.get(i);
            Vector2d forceVector = visualVector.getVector();
            lineString.append(String.format("%.2f;%.2f", forceVector.x(), forceVector.y()));

            if (i != vectorsList.size() - 1) {
                lineString.append(",");
            }
        }

        lineString.append("\n");
    }

    /**
     * Creates a StringBuilder object out of the exported options
     * @param lineString The line string as StringBuilder object
     */
    private static void exportOptions(StringBuilder lineString) {
        SolverType solverType = calculatorController.getSolverType();
        double mass = FreeBodyLogic.getMass();
        boolean netResultChecked = calculatorController.netResultIsSelected;
        char solverId = (solverType == SolverType.NET_ACCELERATION) ? 'A' : 'F';

        lineString.append(String.format("%c,", solverId));
        lineString.append(String.format("%.2f,", mass));
        lineString.append(netResultChecked);

        lineString.append("\n");
    }

    /**
     * Reads the string vector line data
     * @param vectorLineData The vector line data as a string
     */
    private static void readVector(String vectorLineData) {
        if (vectorLineData.isBlank()) {
            return;
        }

        CalculatorController calculatorController = App.getCalculatorController();
        ListView<VisualVector> vectorListView = calculatorController.getVectorListView();

        String[] vectorsStringData = vectorLineData.split(",");

        // test implementation, will be improved later on
        for (String vectorStringData : vectorsStringData) {
            String[] componentsStr = vectorStringData.split(";");

            if (componentsStr.length < 2) {
                continue;
            }

            double xComponent = Double.parseDouble(componentsStr[0]);
            double yComponent = Double.parseDouble(componentsStr[1]);

            Vector2d forceVector = new Vector2d(xComponent, yComponent);

            // Create visual vector
            try {
                String uuid = UUID.randomUUID().toString();
                VectorType vectorType = (calculatorController.getSolverType() == SolverType.NET_ACCELERATION)
                        ? VectorType.FORCE : VectorType.ACCELERATION;

                VisualVector visualVector = new VisualVector(
                        uuid,
                        forceVector,
                        vectorType
                );

                FreeBodyLogic.getVisualVectors().put(visualVector.getUuid(), visualVector);

                switch (vectorType) {
                    case VectorType.FORCE -> FreeBodyLogic.setForceVector(uuid, visualVector.getVector());
                    case VectorType.ACCELERATION -> FreeBodyLogic.setAccelerationVector(uuid, visualVector.getVector());
                }

                vectorListView.getItems().add(visualVector);
                calculatorController.updateVectorOrders();
            } catch (Exception e) {
                // Ignored
            }

        }
    }

    /**
     * Reads the string options line data
     * @param optionsLineData The options line data as a string
     */
    private static void readOptions(String optionsLineData) {
        String[] optionsData = optionsLineData.split(",");

        String solverId = optionsData[0];
        double mass = Double.parseDouble(optionsData[1]);
        boolean showNetResult = Boolean.parseBoolean(optionsData[2]);

        // Set solver type
        String solverName = solverId.equals("A") ? "Net Acceleration" : "Net Force";
        calculatorController.getSolveForComboBox().setValue(solverName);

        // Load mass
        calculatorController.getMassTextField().setText(optionsData[1]);
        FreeBodyLogic.setMass(mass);

        // Load net result check box
        calculatorController.getNetResultCheckBox().setSelected(showNetResult);
    }

    private enum DataType {
        OPTIONS(0),
        VECTOR(1);

        private final int lineIdx;

        DataType(int lineIdx) {
            this.lineIdx = lineIdx;
        }
    }
}
