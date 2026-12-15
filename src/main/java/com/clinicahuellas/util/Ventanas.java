package com.clinicahuellas.util;

import java.io.IOException;

import com.clinicahuellas.App;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;

public class Ventanas {

    public static void configurar(Stage ventana, String fxml, String titulo) throws IOException {
        ventana.setTitle(titulo);
        ventana.setScene(new Scene(FXMLLoader.load(App.class.getResource(fxml))));
        ventana.getIcons().add(new Image(App.class.getResourceAsStream("logo.png")));
    }
}
