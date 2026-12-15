package com.clinicahuellas.controller;

import com.clinicahuellas.service.MascotaService;
import com.clinicahuellas.util.SessionData;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AltaController {

    @FXML
    private TextField txtNombre;
    @FXML
    private ChoiceBox<String> choiceEspecie;
    @FXML
    private DatePicker dateNacimiento;
    @FXML
    private TextField txtDueno;
    @FXML
    private TextField txtTelefono;
    @FXML
    private Button btnGuardar;

    @FXML
    public void initialize() {
        choiceEspecie.getItems().addAll(MascotaService.ESPECIES);
        txtNombre.textProperty().addListener((observable, anterior, nuevo) -> validar());
        choiceEspecie.valueProperty().addListener((observable, anterior, nuevo) -> validar());
        txtDueno.textProperty().addListener((observable, anterior, nuevo) -> validar());
        txtTelefono.textProperty().addListener((observable, anterior, nuevo) -> {
            if (!nuevo.matches("\\d*")) {
                txtTelefono.setText(anterior);
            }
        });
        validar();
    }

    private void validar() {
        boolean faltaNombre = txtNombre.getText().trim().isEmpty();
        boolean faltaEspecie = choiceEspecie.getValue() == null;
        boolean faltaDueno = txtDueno.getText().trim().isEmpty();
        btnGuardar.setDisable(faltaNombre || faltaEspecie || faltaDueno);
    }

    @FXML
    private void guardar() {
        SessionData.getServicio().agregarMascota(txtNombre.getText().trim(), choiceEspecie.getValue(),
                dateNacimiento.getValue(), txtDueno.getText().trim(), txtTelefono.getText());
        cerrar();
    }

    @FXML
    private void cancelar() {
        cerrar();
    }

    private void cerrar() {
        ((Stage) btnGuardar.getScene().getWindow()).close();
    }
}
