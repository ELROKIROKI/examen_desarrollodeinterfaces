package com.clinicahuellas;

import java.io.IOException;

import com.clinicahuellas.dao.MascotaDaoMemoria;
import com.clinicahuellas.service.MascotaService;
import com.clinicahuellas.util.SessionData;
import com.clinicahuellas.util.Ventanas;
import javafx.application.Application;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        MascotaService servicio = new MascotaService(new MascotaDaoMemoria());
        servicio.cargarDatosEjemplo();
        SessionData.setServicio(servicio);
        Ventanas.configurar(stage, "principal.fxml", "Clínica Huellas");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
