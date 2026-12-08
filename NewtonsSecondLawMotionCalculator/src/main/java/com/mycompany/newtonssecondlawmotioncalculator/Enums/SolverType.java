package com.mycompany.newtonssecondlawmotioncalculator.Enums;

import lombok.Getter;

/**
 * SolverType enum that determines which net vector is being solved for
 *
 * @author Daniel Haddadeen (2588731)
 */
public enum SolverType {
    /**
     * SolverType for "Net Acceleration". All input vectors will be "Force" vectors.
     */
    NET_ACCELERATION("Net Acceleration"),

    /**
     * SolverType for "Net Force". All input vectors will be "Acceleration" vectors.
     */
    NET_FORCE("Net Force");

    /**
     * The name of the SolverType as displayed in the "Solve For:" ComboBox.
     */
    @Getter private final String name;

    SolverType(String name) {
        this.name = name;
    }

    /**
     * Fetches and returns the corresponding SolverType according to the given name
     * @param name The name of the SolverType
     * @return The SolverType
     */
    public static SolverType fromName(String name) {
        for (SolverType solverType : SolverType.values()) {
            if (solverType.getName().equals(name)) {
                return solverType;
            }
        }

        return null;
    }
}
