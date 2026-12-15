package com.clinicahuellas;

import java.io.IOException;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        stage.setTitle("Clínica Huellas");
        stage.setScene(new Scene(new BorderPane(), 600, 400));
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
