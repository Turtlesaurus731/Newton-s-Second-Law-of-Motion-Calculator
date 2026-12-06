package com.mycompany.newtonssecondlawmotioncalculator;

import lombok.Getter;

public enum SolverType {
    NET_ACCELERATION("Net Acceleration"),
    NET_FORCE("Net Force");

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
