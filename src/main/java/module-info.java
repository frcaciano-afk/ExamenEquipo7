module com.example.examenequipo7 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.example.examenequipo7 to javafx.fxml;
    exports com.example.examenequipo7;
    exports com.example.examenequipo7.model;
}