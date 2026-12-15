module clinicahuellas {
    requires javafx.controls;
    requires javafx.fxml;

    exports com.clinicahuellas;
    opens com.clinicahuellas to javafx.fxml;
    opens com.clinicahuellas.model to javafx.base;
}
