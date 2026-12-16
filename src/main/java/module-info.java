module com.example.examenequipo7 {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.examenequipo7 to javafx.fxml;
    exports com.example.examenequipo7;
}