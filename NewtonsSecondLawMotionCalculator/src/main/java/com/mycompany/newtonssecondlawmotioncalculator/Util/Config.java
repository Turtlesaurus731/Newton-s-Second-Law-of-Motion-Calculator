package com.mycompany.newtonssecondlawmotioncalculator.Util;

import com.mycompany.newtonssecondlawmotioncalculator.Enums.VectorType;
import javafx.scene.paint.Color;

import java.util.HashMap;
import java.util.Map;

/**
 * Config Utility Class containing useful constants
 *
 * @author Daniel Haddadeen (2588731)
 */
public class Config {
    // How much of the half-canvas the maximum vector covers in %
    public static final double MAX_VECTOR_COVERAGE = 0.90;

    // How much of the net vector's length the net result visual vector will cover.
    public static final double RENDERED_RESULT_VECTOR_RATIO = 0.5;

    // Vector color themes map depending on whether dark theme is on or not
    public static final Map<Boolean, Map<VectorType, Color>> vectorTypeToColor = new HashMap<>() {
        {
            // Light Mode Colors
            put(false, new HashMap<>() {
                {
                    put(VectorType.FORCE, Color.BLACK);
                    put(VectorType.NET_FORCE, Color.GREEN);
                    put(VectorType.ACCELERATION, Color.rgb(171, 87, 158));
                    put(VectorType.NET_ACCELERATION, Color.rgb(199, 125, 85));
                }
            });

            // Dark Mode Colors
            put(true, new HashMap<>() {
                {
                    put(VectorType.FORCE, Color.LIGHTGRAY);
                    put(VectorType.NET_FORCE, Color.rgb(108, 240, 156));
                    put(VectorType.ACCELERATION, Color.rgb(193, 138, 183));
                    put(VectorType.NET_ACCELERATION, Color.rgb(255, 156, 102));
                }
            });
        }
    };

    // Map for vector type to units
    public static final Map<VectorType, String> units = new HashMap<>() {
        {
            put(VectorType.NET_ACCELERATION, "m/s^2");
            put(VectorType.ACCELERATION, "m/s^2");
            put(VectorType.NET_FORCE, "N");
            put(VectorType.FORCE, "N");

        }
    };
}
