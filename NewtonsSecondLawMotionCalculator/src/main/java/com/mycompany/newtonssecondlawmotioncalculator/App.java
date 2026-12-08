package com.mycompany.newtonssecondlawmotioncalculator;

import com.mycompany.newtonssecondlawmotioncalculator.Controllers.CalculatorController;
import com.mycompany.newtonssecondlawmotioncalculator.Systems.FreeBodyDiagram;
import com.mycompany.newtonssecondlawmotioncalculator.Systems.ImportExportManager;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import lombok.Getter;

import java.io.IOException;

/**
 * JavaFX App
 */
public class App extends Application {

    @Getter private static Stage stage;
    @Getter private static Scene scene;

    // Cached reference for CalculatorController. This is used by various other classes for quick access.
    @Getter protected static CalculatorController calculatorController;

    @Override
    public void start(Stage primaryStage) throws IOException {
        stage = primaryStage;

        FXMLLoader calculatorFXML = getFXMLLoader("calculator");
        Parent root = calculatorFXML.load();
        calculatorController = calculatorFXML.getController();

        // Initializes all the necessary manager classes
        FreeBodyDiagram.initialize();
        ImportExportManager.initialize();

        scene = new Scene(root);
        stage.setTitle("Force Vector Calculator");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    static void setRoot(String fxml) throws IOException {
        scene.setRoot(getFXMLLoader(fxml).load());
    }

    /**
     * Gets the FXML loader for an FXML file
     * @param fxml The file name of the FXML
     * @return The FXMLLoader of the FXML
     */
    public static FXMLLoader getFXMLLoader(String fxml) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource(fxml + ".fxml"));
            return fxmlLoader;
        } catch(Exception e) {
            return null;
        }
    }

    public static void main(String[] args) {
        launch();
    }

}