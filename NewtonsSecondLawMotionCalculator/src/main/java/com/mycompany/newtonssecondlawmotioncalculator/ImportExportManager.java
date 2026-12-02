package com.mycompany.newtonssecondlawmotioncalculator;

import javafx.stage.FileChooser;
import org.joml.Vector2d;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ImportExportManager {
    public static void importFile() throws FileNotFoundException {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select a file to import");

        fileChooser.getExtensionFilters().add(new FileChooser.ExtensionFilter("Import File", "*.csv"));

        File selectedFile = fileChooser.showOpenDialog(App.getStage());

        if (selectedFile == null) {
            return;
        }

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

    private static void exportFile() {
        FileChooser fileSaver = new FileChooser();
        fileSaver.setTitle("Select a location to export the file");

        fileSaver.showSaveDialog(App.getStage());
    }

    private static StringBuilder exportVector(StringBuilder lineString) {
        List<Vector2d> forceVectorsList = new ArrayList<>(FreeBodyLogic.getForceVectors().values());

        for (int i = 0; i < forceVectorsList.size(); i++) {
            Vector2d forceVector = forceVectorsList.get(i);
            lineString.append(String.format("%.2f-%.2f", forceVector.x(), forceVector.y()));

            if (i != forceVectorsList.size() - 1) {
                lineString.append(",");
            }
        }

        return  lineString;
    }

    private static StringBuilder exportOptions(StringBuilder lineString) {
        double mass = FreeBodyLogic.getMass();
        boolean netAccelerationChecked = CalculatorController.netAccelerationIsSelected;

        lineString.append(String.format("%.2f,", mass));
        lineString.append(netAccelerationChecked);

        return lineString;
    }



    /**
     * Reads the string vector line data
     * @param vectorLineData The vector line data as a string
     */
    private static void readVector(String vectorLineData) {
        String[] vectorsData = vectorLineData.split(",");
    }

    /**
     * Reads the string options line data
     * @param optionsLineData The options line data as a string
     */
    private static void readOptions(String optionsLineData) {
        String[] optionsData = optionsLineData.split(",");
    }

    private enum DataType {
        VECTOR(0),
        OPTIONS(1);

        private int lineIdx;

        DataType(int lineIdx) {
            this.lineIdx = lineIdx;
        }
    }
}
