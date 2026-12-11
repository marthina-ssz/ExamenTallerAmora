module cl.duoc.talleramora {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires jdk.jdi;
    requires java.sql;

    opens cl.duoc.talleramora to javafx.fxml;
    exports cl.duoc.talleramora;

    opens cl.duoc.talleramora.controller to javafx.fxml;
    exports cl.duoc.talleramora.controller;

    opens cl.duoc.talleramora.model to javafx.fxml;
    exports cl.duoc.talleramora.model;
}