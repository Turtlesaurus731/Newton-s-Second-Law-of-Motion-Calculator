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
    /**
     * How much of the canvas the vectors will cover in length (in %, e.g: 0.90)
     */
    public static final double MAX_VECTOR_COVERAGE = 0.90;

    /**
     * How much of the net input vector's length the net result visual vector will cover
     * in length (in %, e.g: 0.50)
     */
    public static final double RENDERED_RESULT_VECTOR_RATIO = 0.5;

    /**
     * The map of the vector colors according to the theme.
     * First map is indexed with a boolean key (true -> Dark theme color set, False -> Light theme color set).
     * Second map is indexed with the VectorType to obtain its corresponding color depending on theme.
     */
    // Vector color themes map depending on whether dark theme is on or not
    public static final Map<Boolean, Map<VectorType, Color>> VECTOR_TYPE_TO_COLOR = new HashMap<>() {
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

    /**
     * The map of the units of each VectorType.
     * Indexed using the VectorType as a key, the value is the unit in string.
     */
    // Map for vector type to UNITS
    public static final Map<VectorType, String> UNITS = new HashMap<>() {
        {
            put(VectorType.NET_ACCELERATION, "m/s^2");
            put(VectorType.ACCELERATION, "m/s^2");
            put(VectorType.NET_FORCE, "N");
            put(VectorType.FORCE, "N");

        }
    };

    private Config() {
        throw new Error("Config is a utility class. It cannot be instantiated");
    }
}
