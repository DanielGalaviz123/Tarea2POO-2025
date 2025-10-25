module com.example.catalogodemelodias {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.catalogodemelodias to javafx.fxml;
    exports com.example.catalogodemelodias;
}