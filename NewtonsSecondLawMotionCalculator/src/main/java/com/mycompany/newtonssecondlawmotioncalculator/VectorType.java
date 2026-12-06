package com.mycompany.newtonssecondlawmotioncalculator;

import lombok.Getter;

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
