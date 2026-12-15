module clinicahuellas {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.clinicahuellas;
    opens com.clinicahuellas to javafx.fxml;
}
