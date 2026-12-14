module com.example.centrohidraulico_et {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.example.centrohidraulico_et to javafx.fxml;
    opens com.example.centrohidraulico_et.controller to javafx.fxml;
    exports com.example.centrohidraulico_et;
    exports com.example.centrohidraulico_et.controller;
}