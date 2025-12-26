module com.example.medical_clinic {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;

    opens com.example.medical_clinic to javafx.fxml;
    exports com.example.medical_clinic;
}