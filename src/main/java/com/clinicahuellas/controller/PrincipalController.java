package com.clinicahuellas.controller;

import com.clinicahuellas.model.Mascota;
import com.clinicahuellas.service.MascotaService;
import com.clinicahuellas.util.SessionData;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class PrincipalController {

    @FXML
    private TableView<Mascota> tabla;
    @FXML
    private TableColumn<Mascota, String> colNombre;
    @FXML
    private TableColumn<Mascota, String> colEspecie;
    @FXML
    private TableColumn<Mascota, String> colDueno;
    @FXML
    private TextField txtBuscar;
    @FXML
    private ChoiceBox<String> choiceEspecie;

    private MascotaService servicio = SessionData.getServicio();

    @FXML
    public void initialize() {
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colEspecie.setCellValueFactory(new PropertyValueFactory<>("especie"));
        colDueno.setCellValueFactory(new PropertyValueFactory<>("nombreDueno"));
        choiceEspecie.getItems().add("Todas");
        choiceEspecie.getItems().addAll(MascotaService.ESPECIES);
        choiceEspecie.setValue("Todas");
        txtBuscar.textProperty().addListener((observable, anterior, nuevo) -> cargarTabla());
        choiceEspecie.valueProperty().addListener((observable, anterior, nuevo) -> cargarTabla());
        cargarTabla();
    }

    private void cargarTabla() {
        tabla.setItems(FXCollections.observableArrayList(servicio.buscar(txtBuscar.getText(), choiceEspecie.getValue())));
    }
}
