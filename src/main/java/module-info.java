module cl.duoc.talleramora {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.talleramora to javafx.fxml;
    exports cl.duoc.talleramora;
}