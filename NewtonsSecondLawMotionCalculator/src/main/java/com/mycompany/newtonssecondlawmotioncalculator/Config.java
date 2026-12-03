package com.mycompany.newtonssecondlawmotioncalculator;

import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.Map;

public class Config {
    // How much of the half-canvas the maximum vector covers in %
    public static final double MAX_VECTOR_COVERAGE = 0.90;

    // How much of the net force visual vector's length the net acceleration
    // visual vector will cover.
    public static final double RENDERED_ACCELERATION_VECTOR_RATIO = 0.5;

    // How much of the net force vector's length the acceleration should cover in %
    public static final double MAX_ACCELERATION_VECTOR_COVERAGE = 0.70;

    public static final Map<Boolean, Map<VectorType, Color>> vectorTypeToColor = new HashMap<>() {
        {
            // Light Mode Color Scheme
            put(false, new HashMap<>() {
                {
                    put(VectorType.FORCE, Color.BLACK);
                    put(VectorType.NET_FORCE, Color.GREEN);
                    put(VectorType.ACCELERATION, Color.BLUE);
                    put(VectorType.NET_ACCELERATION, Color.ORANGE);
                }
            });

            // Dark Mode Color Scheme
            put(true, new HashMap<>() {
                {
                    put(VectorType.FORCE, Color.BLACK);
                    put(VectorType.NET_FORCE, Color.GREEN);
                    put(VectorType.ACCELERATION, Color.BLUE);
                    put(VectorType.NET_ACCELERATION, Color.ORANGE);
                }
            });
        }
    };
}
