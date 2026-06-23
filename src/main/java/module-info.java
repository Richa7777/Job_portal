module com.jobportal.jobportalmanagementsystem {

    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    exports com.jobportal;
    exports com.jobportal.controller;

    opens com.jobportal to javafx.fxml, javafx.graphics;
    opens com.jobportal.controller to javafx.fxml;
    opens com.jobportal.model to javafx.base;
}