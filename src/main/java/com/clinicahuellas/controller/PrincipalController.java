package com.clinicahuellas.controller;

import java.io.IOException;

import com.clinicahuellas.model.Mascota;
import com.clinicahuellas.service.MascotaService;
import com.clinicahuellas.util.SessionData;
import com.clinicahuellas.util.Ventanas;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.Label;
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
    @FXML
    private Button btnEliminar;
    @FXML
    private Label lblResumen;
    @FXML
    private Button btnFicha;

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
        btnEliminar.disableProperty().bind(tabla.getSelectionModel().selectedItemProperty().isNull());
        btnFicha.disableProperty().bind(tabla.getSelectionModel().selectedItemProperty().isNull());
        cargarTabla();
        actualizarResumen();
    }

    private void cargarTabla() {
        tabla.setItems(FXCollections.observableArrayList(servicio.buscar(txtBuscar.getText(), choiceEspecie.getValue())));
    }

    private void actualizarResumen() {
        String texto = "";
        for (String especie : MascotaService.ESPECIES) {
            texto += especie + ": " + servicio.contarPorEspecie(especie) + "     ";
        }
        texto += "Total facturado: " + String.format("%.2f €", servicio.totalFacturado());
        lblResumen.setText(texto);
    }

    @FXML
    private void eliminar() {
        Mascota seleccionada = tabla.getSelectionModel().getSelectedItem();
        Alert alerta = new Alert(Alert.AlertType.CONFIRMATION);
        alerta.setTitle("Eliminar mascota");
        alerta.setHeaderText("¿Eliminar a " + seleccionada.getNombre() + "?");
        alerta.setContentText("Se borrará también su historial de visitas.");
        if (alerta.showAndWait().orElse(ButtonType.CANCEL) == ButtonType.OK) {
            servicio.eliminarMascota(seleccionada);
            cargarTabla();
            actualizarResumen();
        }
    }

    @FXML
    private void nuevaMascota() throws IOException {
        Ventanas.abrirModal("alta.fxml", "Alta de mascota", tabla.getScene().getWindow());
        cargarTabla();
        actualizarResumen();
    }

    @FXML
    private void verFicha() throws IOException {
        SessionData.setMascotaSeleccionada(tabla.getSelectionModel().getSelectedItem());
        Ventanas.abrirModal("ficha.fxml", "Ficha de mascota", tabla.getScene().getWindow());
        actualizarResumen();
    }
}
