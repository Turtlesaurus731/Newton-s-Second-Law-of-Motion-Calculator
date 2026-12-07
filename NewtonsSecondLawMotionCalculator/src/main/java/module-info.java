module com.mycompany.newtonssecondlawmotioncalculator {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.joml;
    requires static lombok;
    requires java.base;
    requires java.desktop;

    opens com.mycompany.newtonssecondlawmotioncalculator to javafx.fxml;
    exports com.mycompany.newtonssecondlawmotioncalculator;
    exports com.mycompany.newtonssecondlawmotioncalculator.Controllers;
    opens com.mycompany.newtonssecondlawmotioncalculator.Controllers to javafx.fxml;
    exports com.mycompany.newtonssecondlawmotioncalculator.Enums;
    opens com.mycompany.newtonssecondlawmotioncalculator.Enums to javafx.fxml;
    exports com.mycompany.newtonssecondlawmotioncalculator.Util;
    opens com.mycompany.newtonssecondlawmotioncalculator.Util to javafx.fxml;
    exports com.mycompany.newtonssecondlawmotioncalculator.Systems;
    opens com.mycompany.newtonssecondlawmotioncalculator.Systems to javafx.fxml;
}
