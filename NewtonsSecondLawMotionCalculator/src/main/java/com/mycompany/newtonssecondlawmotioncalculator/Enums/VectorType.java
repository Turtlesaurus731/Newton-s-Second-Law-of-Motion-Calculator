package com.mycompany.newtonssecondlawmotioncalculator.Enums;

import lombok.Getter;

/**
 * VectorType enum that determines the vector type of specified visual vector
 *
 * @author Daniel Haddadeen (2588731)
 */
public enum VectorType {
    NET_ACCELERATION("Net Acceleration"),
    NET_FORCE("Net Force"),
    FORCE("Force"),
    ACCELERATION("Acceleration");

    @Getter private final String name;

    VectorType(String name) {
        this.name = name;
    }
}
