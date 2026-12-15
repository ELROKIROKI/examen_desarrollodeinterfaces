package com.clinicahuellas.util;

import java.io.IOException;

import com.clinicahuellas.App;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

public class Ventanas {

    public static void configurar(Stage ventana, String fxml, String titulo) throws IOException {
        ventana.setTitle(titulo);
        ventana.setScene(new Scene(FXMLLoader.load(App.class.getResource(fxml))));
        ventana.getIcons().add(new Image(App.class.getResourceAsStream("logo.png")));
    }

    public static void abrirModal(String fxml, String titulo, Window padre) throws IOException {
        Stage ventana = new Stage();
        configurar(ventana, fxml, titulo);
        ventana.initModality(Modality.WINDOW_MODAL);
        ventana.initOwner(padre);
        ventana.showAndWait();
    }
}
