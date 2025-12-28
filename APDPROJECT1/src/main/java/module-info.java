module com.example.apdproject1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging;
    requires java.sql;

    opens com.example.apdproject1 to javafx.fxml;
    opens com.example.apdproject1.controllers to javafx.fxml;
    opens com.example.apdproject1.model to javafx.base;

    exports com.example.apdproject1;
    exports com.example.apdproject1.controllers;
}
