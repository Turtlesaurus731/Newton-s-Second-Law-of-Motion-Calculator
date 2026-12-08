package com.mycompany.newtonssecondlawmotioncalculator.Systems;

import com.mycompany.newtonssecondlawmotioncalculator.App;
import com.mycompany.newtonssecondlawmotioncalculator.Controllers.CalculatorController;
import com.mycompany.newtonssecondlawmotioncalculator.Controllers.VectorHoverDetailsController;
import com.mycompany.newtonssecondlawmotioncalculator.Enums.VectorType;
import com.mycompany.newtonssecondlawmotioncalculator.Util.Arrow;
import com.mycompany.newtonssecondlawmotioncalculator.Util.Config;
import javafx.animation.Interpolator;
import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.fxml.FXMLLoader;
import javafx.scene.Cursor;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ListView;
import javafx.scene.effect.DropShadow;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;
import javafx.scene.shape.Polygon;
import javafx.scene.transform.Scale;
import javafx.util.Duration;
import lombok.Getter;
import lombok.Setter;
import org.joml.Vector2d;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

/**
 * VisualVector utility class that handles listeners for the vectors, animations and rendering
 *
 * @author Daniel Haddadeen (2588731), Patrick Huy The Tran (2584955)
 */
@Getter
public class VisualVector {
    private String uuid;
    private final Vector2d vector;
    @Setter private VectorType vectorType;
    private FXMLLoader arrowLoader;
    private Arrow arrowController;
    private Pane arrowRoot;
    private Line arrowLine;
    private Polygon arrowHead;
    private Color color;
    private BooleanProperty hovering = new SimpleBooleanProperty(false);
    @Setter private int order;
    private Timeline hoverPulseAnimation;
    private final Scale arrowHeadScale = new Scale(1, 1);

    /**
     * Constructs a visual vector given a UUID, a Vector, and a VectorType
     * @param uuid The UUID of the visual vector
     * @param vector The physics vector to associate to the visual vector
     * @param vectorType The VectorType of the VisualVector
     * @throws IOException The IOException in case arrow doesn't initialize properly
     */
    public VisualVector(String uuid, Vector2d vector, VectorType vectorType) throws IOException {
        this.uuid = uuid;
        this.vector = vector;
        this.vectorType = vectorType;

        initializeArrow();
        initializeColor();
        initializeHovering();
    }

    /**
     * Constructs a visual vector using only a given VectorType
     * @param vectorType The VectorType for the VisualVector
     * @throws IOException The IOException if the arrow is not initialized properly
     */
    public VisualVector(VectorType vectorType) throws IOException {
        this.uuid = UUID.randomUUID().toString();
        this.vector = new Vector2d();
        this.vectorType = vectorType;

        initializeArrow();
        initializeColor();
        initializeHovering();
    }

    /**
     * Constructs a visual vector using only a given VectorType and color. The passed
     * color will override default colors.
     * @param vectorType The VectorType for the VisualVector
     * @param color The color the VisualVector's arrow will be rendered in
     * @throws IOException The IOException if the arrow is not initialized properly
     */
    public VisualVector(VectorType vectorType, Color color) throws IOException {
        this.uuid = UUID.randomUUID().toString();
        this.vector = new Vector2d();
        this.vectorType = vectorType;

        // Overrides the color initialization if given a specific one
        this.color = color;

        initializeArrow();
        initializeHovering();
    }

    /**
     * Initializes ArrowController and caches arrow nodes for the VisualVector
     * @throws IOException The IO exception in case the loader didn't initialize properly
     */
    public void initializeArrow() throws IOException {
        this.arrowLoader = App.getFXMLLoader("arrow");
        arrowLoader.load();
        this.arrowController = arrowLoader.getController();
        arrowController.setColor(color);

        this.arrowRoot = arrowLoader.getRoot();
        this.arrowLine = arrowController.getArrowLine();
        this.arrowHead = arrowController.getArrowHead();

        arrowRoot.setCursor(Cursor.HAND);

        // Arrow root mouse events only trigger for arrow line and head
        arrowRoot.setPickOnBounds(false);
    }

    /**
     * Initializes the hovering system for the vector
     */
    public void initializeHovering() {
        // Initialize handlers
        arrowRoot.setOnMouseEntered(this::handleOnMouseEnter);
        arrowRoot.setOnMouseExited(this::handleOnMouseExit);
        arrowRoot.setOnMouseMoved(this::updateInfoPosition);
        arrowRoot.setOnMouseClicked(this::selectVector);

        // Initialize hover animation
        hoverPulseAnimation = new Timeline(new KeyFrame(Duration.millis(650),
                new KeyValue(arrowLine.strokeWidthProperty(), 8.0, Interpolator.EASE_BOTH),
                new KeyValue(arrowHeadScale.xProperty(), 1.35, Interpolator.EASE_BOTH),
                new KeyValue(arrowHeadScale.yProperty(), 1.35, Interpolator.EASE_BOTH)));
        hoverPulseAnimation.setCycleCount(Timeline.INDEFINITE);
        hoverPulseAnimation.setAutoReverse(true);
    }

    /**
     * Renders the arrow for the visual vector
     * @param originX The starting point X
     * @param originY The starting point Y
     * @param endX The end point X
     * @param endY The end point Y
     * @return The root of the arrow created
     */
    public Pane render(double originX, double originY, double endX, double endY) {
        arrowController.setPoints(originX, endX, originY, endY);
        arrowController.setColor(color);
        return arrowRoot;
    }

    /**
     * Handles a mouse enter event for the arrow root
     * @param event The mouse event
     */
    private void handleOnMouseEnter(MouseEvent event) {
        hovering.set(true);
        
        CalculatorController calculatorController = App.getCalculatorController();
        VectorHoverDetailsController hoverDetailsController = calculatorController.getHoverDetailsController();

        // Update the hover box
        if (hoverDetailsController != null) {
           hoverDetailsController.show(this);
        }

        // Sets the component vectors
        VisualVector componentX = FreeBodyDiagram.getComponentVectorX();
        VisualVector componentY = FreeBodyDiagram.getComponentVectorY();

        componentX.setVectorType(vectorType);
        componentY.setVectorType(vectorType);

        componentX.setVector(new Vector2d(vector.x(), 0));
        componentY.setVector(new Vector2d(0, vector.y()));

        FreeBodyDiagram.renderArrow(componentX);
        FreeBodyDiagram.renderArrow(componentY);

        // Pulse animation start & shadow effect
        arrowLine.setStrokeWidth(5.0);
        arrowHeadScale.setX(1);
        arrowHeadScale.setY(1);
        arrowHeadScale.setPivotX(arrowLine.getEndX());
        arrowHeadScale.setPivotY(arrowLine.getEndY());
        arrowHead.getTransforms().setAll(arrowHeadScale);
        hoverPulseAnimation.playFromStart();

        arrowRoot.setEffect(new DropShadow(12, Color.BLACK));

        updateInfoPosition(event);
    }

    /**
     * Handles a mouse exit event for the arrow root
     * @param event The mouse event
     */
    private void handleOnMouseExit(MouseEvent event) {
        hovering.set(false);

        CalculatorController calculatorController = App.getCalculatorController();
        VectorHoverDetailsController hoverDetailsController = calculatorController.getHoverDetailsController();

        // Hide the component vectors
        VisualVector componentX = FreeBodyDiagram.getComponentVectorX();
        VisualVector componentY = FreeBodyDiagram.getComponentVectorY();

        componentX.setVector(new Vector2d());
        componentY.setVector(new Vector2d());

        FreeBodyDiagram.renderArrow(componentX);
        FreeBodyDiagram.renderArrow(componentY);

        // Pulse animation stop
        hoverPulseAnimation.stop();
        arrowLine.setStrokeWidth(5.0);
        arrowHeadScale.setX(1);
        arrowHeadScale.setY(1);
        arrowHead.getTransforms().remove(arrowHeadScale);

        arrowRoot.setEffect(null);

        hoverDetailsController.hide();
    }

    /**
     * Updates the position of the info box upon mouse move or mouse enter
     * @param event The mouse event
     */
    private void updateInfoPosition(MouseEvent event) {
        CalculatorController calculatorController = App.getCalculatorController();
        VBox hoverDetailsRoot = calculatorController.getHoverDetailsRoot();

        if (!hovering.get() || calculatorController.getHoverDetailsRoot() == null) {
            return;
        }

        double mousePosX = event.getSceneX();
        double mousePosY = event.getSceneY();

        double boundsX = hoverDetailsRoot.getWidth();
        double boundsY = hoverDetailsRoot.getHeight();

        hoverDetailsRoot.setLayoutX(mousePosX - boundsX / 2);
        hoverDetailsRoot.setLayoutY(mousePosY - boundsY + 35);
    }

    /**
     * Initializes the visual vector's color, and updates it in the future
     * according to which theme is currently set & vector type.
     */
    private void initializeColor() {
        CheckBox darkModeToggleCheckBox = App.getCalculatorController().getDarkModeToggleCheckBox();

        updateColor(darkModeToggleCheckBox.isSelected());

        darkModeToggleCheckBox.selectedProperty().addListener(ov -> {
            updateColor(darkModeToggleCheckBox.isSelected());
        });
    }

    /**
     * Updates the color according to the corresponding color set (Dark/Light)
     * @param isDarkMode Whether the application is in dark mode or not
     */
    private void updateColor(boolean isDarkMode) {
        Map<VectorType, Color> vectorTypeColorMap = Config.VECTOR_TYPE_TO_COLOR.get(isDarkMode);
        color = vectorTypeColorMap.get(vectorType);

        if (arrowController != null) {
            arrowController.setColor(color);
        }
    }

    /**
     * Selects the vector in the list view after being clicked
     * @param event The mouse event
     */
    private void selectVector(MouseEvent event) {
        ListView<VisualVector> vectorListView = App.getCalculatorController().getVectorListView();

        // Select or deselect depending on if hte vector is already chosen in the list view
        if ((order - 1) == vectorListView.getSelectionModel().getSelectedIndex()) {
            vectorListView.getSelectionModel().select(null);
        } else if ((order - 1) < vectorListView.getItems().size() && (order - 1) >= 0) {
            vectorListView.getSelectionModel().select(order - 1);
        }
    }

    /**
     * Updates stored vector physics coordinates (used by net force and net acceleration on re-render).
     * @param newVector The new vector physics coordinates
     */
    public void setVector(Vector2d newVector) {
        if (newVector != null) {
            this.vector.set(newVector);
        }
    }

    /**
     * Returns a separate copy of the stored vector in visual vector to prevent mutations
     * @return The copy of the stored vector
     */
    public Vector2d getVector() {
        return new Vector2d(vector);
    }

    @Override
    public String toString() {
        return String.format("[%.1f, %.1f] %s Vector %d", vector.x(), vector.y(), vectorType.getName(), order);
    }
}
