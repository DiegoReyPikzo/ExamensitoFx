module com.example.exadieguiniiii {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.desktop;

    opens com.example.exadieguiniiii to javafx.fxml;
    exports com.example.exadieguiniiii;
}