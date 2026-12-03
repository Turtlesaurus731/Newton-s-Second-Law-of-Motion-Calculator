package com.mycompany.newtonssecondlawmotioncalculator;

import javafx.collections.ObservableList;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.stage.FileChooser;
import org.joml.Vector2d;

import java.io.*;
import java.util.*;

public class ImportExportManager {
    private static CalculatorController calculatorController;

    /**
     * Initializes the ImportExportManager &
     * cache the CalculatorController reference
     */
    public static void initialize() {
        calculatorController = App.getCalculatorController();
    }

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
                    case VECTOR -> readVector(line);
                    case OPTIONS -> readOptions(line);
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

            exportVector(data);
            exportOptions(data);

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
        List<VisualVector> forceVectorsList = calculatorController.getForceVectorListView().getItems();

        for (int i = 0; i < forceVectorsList.size(); i++) {
            VisualVector forceVisualVector = forceVectorsList.get(i);
            Vector2d forceVector = forceVisualVector.getVector();
            lineString.append(String.format("%.2f;%.2f", forceVector.x(), forceVector.y()));

            if (i != forceVectorsList.size() - 1) {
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
        double mass = FreeBodyLogic.getMass();
        boolean netAccelerationChecked = calculatorController.netAccelerationIsSelected;

        lineString.append(String.format("%.2f,", mass));
        lineString.append(netAccelerationChecked);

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
        ListView<VisualVector> forceVectorListView = calculatorController.getForceVectorListView();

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

                VisualVector forceVisualVector = new VisualVector(
                        uuid,
                        forceVector,
                        VectorType.FORCE
                );

                FreeBodyLogic.getVisualVectors().put(forceVisualVector.getUuid(), forceVisualVector);
                FreeBodyLogic.setForceVector(uuid, forceVisualVector.getVector());

                forceVectorListView.getItems().add(forceVisualVector);
                calculatorController.updateForceVectorOrders();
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

        double mass = Double.parseDouble(optionsData[0]);
        boolean showNetAcceleration = Boolean.parseBoolean(optionsData[1]);

        // Load mass
        calculatorController.getMassTextField().setText(optionsData[0]);
        FreeBodyLogic.setMass(mass);

        // Load net acceleration check box
        calculatorController.getNetAccelerationCheckBox().setSelected(showNetAcceleration);
    }

    private enum DataType {
        VECTOR(0),
        OPTIONS(1);

        private final int lineIdx;

        DataType(int lineIdx) {
            this.lineIdx = lineIdx;
        }
    }
}
