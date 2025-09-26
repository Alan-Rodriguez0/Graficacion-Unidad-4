module com.eduardsystems.rellenoiluminacionysombreado {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires javafx.graphics;
    requires java.desktop;

    opens com.eduardsystems.rellenoiluminacionysombreado to javafx.fxml;
    exports com.eduardsystems.rellenoiluminacionysombreado;
    exports com.eduardsystems.rellenoiluminacionysombreado.controller;
    opens com.eduardsystems.rellenoiluminacionysombreado.controller to javafx.fxml;
    exports com.eduardsystems.rellenoiluminacionysombreado.tecnicas;
    opens com.eduardsystems.rellenoiluminacionysombreado.tecnicas to javafx.fxml;
}