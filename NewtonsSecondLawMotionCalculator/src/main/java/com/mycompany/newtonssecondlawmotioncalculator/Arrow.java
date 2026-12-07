/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.newtonssecondlawmotioncalculator;

import java.net.URL;
import java.util.ResourceBundle;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import lombok.Getter;

/**
 * FXML Controller Class for vector arrow
 *
 * @author Daniel Haddadeen (2588731)
 */
public class Arrow implements Initializable {

    @FXML
    @Getter private Pane arrowPane;
    @FXML
    @Getter private Line arrowLine;
    @FXML
    @Getter private Polygon arrowHead;

    private double arrowHeadLength = 10;
    private double arrowHeadAngle = Math.toRadians(60);

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        arrowLine.startXProperty().addListener(obs -> updateArrowHead());
    }

    /**
     * Sets the new points the arrow should be positioned in. Updates the direction of the arrow head as well
     * @param startX The starting X position of the arrow
     * @param endX The ending X position of the arrow
     * @param startY The starting Y position of the arrow
     * @param endY The ending Y position of the arrow
     */
    public void setPoints(double startX, double endX, double startY, double endY) {
        arrowLine.setStartX(startX);
        arrowLine.setEndX(endX);
        arrowLine.setStartY(startY);
        arrowLine.setEndY(endY);

        updateArrowHead();
    }

    /**
     * Updates the color of all the components of the arrow
     * @param color The color to set the components of the arrow to
     */
    public void setColor(Color color) {
        arrowLine.setStroke(color);
        arrowHead.setFill(color);
    }

    /**
     * Updates the direction the arrow head is pointing in depending on the angle the starting position
     * and ending position are in.
     */
    public void updateArrowHead() {
        double startX = arrowLine.getStartX();
        double endX = arrowLine.getEndX();
        double startY = arrowLine.getStartY();
        double endY = arrowLine.getEndY();

        double angle = Math.atan2(endY - startY, endX - startX);

        double headHeight = arrowHeadLength * Math.cos(arrowHeadAngle);
        double tipX = endX + headHeight * Math.cos(angle);
        double tipY = endY + headHeight * Math.sin(angle);

        double x1 = endX - arrowHeadLength * Math.cos(angle - arrowHeadAngle);
        double y1 = endY - arrowHeadLength * Math.sin(angle - arrowHeadAngle);
        double x2 = endX - arrowHeadLength * Math.cos(angle + arrowHeadAngle);
        double y2 = endY - arrowHeadLength * Math.sin(angle + arrowHeadAngle);

        arrowHead.getPoints().setAll(tipX, tipY, x1, y1, x2, y2);
    }

    /**
     * Sets the length of the arrow head
     * @param arrowHeadLength The length of the arrow head
     */
    public void setArrowHeadLength(double arrowHeadLength) {
        this.arrowHeadLength = arrowHeadLength;
        updateArrowHead();
    }

    /**
     * Sets the arrow head angle and recalculates its shape)
     * @param arrowHeadAngle The arrow head angle in degrees
     */
    public void setArrowHeadAngle(double arrowHeadAngle) {
        this.arrowHeadAngle = arrowHeadAngle;
        updateArrowHead();
    }
}
