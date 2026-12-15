package com.clinicahuellas.controller;

import java.time.LocalDate;

import com.clinicahuellas.model.Mascota;
import com.clinicahuellas.model.Visita;
import com.clinicahuellas.util.SessionData;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class FichaController {

    @FXML
    private Label lblNombre;
    @FXML
    private Label lblEspecie;
    @FXML
    private Label lblNacimiento;
    @FXML
    private Label lblDueno;
    @FXML
    private Label lblTelefono;
    @FXML
    private Label lblUltimaVisita;
    @FXML
    private TableView<Visita> tablaVisitas;
    @FXML
    private TableColumn<Visita, LocalDate> colFecha;
    @FXML
    private TableColumn<Visita, String> colMotivo;
    @FXML
    private TableColumn<Visita, Double> colImporte;
    @FXML
    private Label lblTotales;
    @FXML
    private Button btnCerrar;

    private Mascota mascota = SessionData.getMascotaSeleccionada();

    @FXML
    public void initialize() {
        lblNombre.setText(mascota.getNombre());
        lblEspecie.setText(mascota.getEspecie());
        if (mascota.getFechaNacimiento() == null) {
            lblNacimiento.setText("No indicada");
        } else {
            lblNacimiento.setText(mascota.getFechaNacimiento().toString());
        }
        lblDueno.setText(mascota.getNombreDueno());
        if (mascota.getTelefonoDueno().isEmpty()) {
            lblTelefono.setText("No indicado");
        } else {
            lblTelefono.setText(mascota.getTelefonoDueno());
        }

        colFecha.setCellValueFactory(new PropertyValueFactory<>("fecha"));
        colMotivo.setCellValueFactory(new PropertyValueFactory<>("motivo"));
        colImporte.setCellValueFactory(new PropertyValueFactory<>("importe"));
        colImporte.setCellFactory(columna -> new TableCell<>() {
            @Override
            protected void updateItem(Double importe, boolean vacio) {
                super.updateItem(importe, vacio);
                if (vacio) {
                    setText(null);
                } else {
                    setText(String.format("%.2f €", importe));
                }
            }
        });

        actualizarVisitas();
    }

    private void actualizarVisitas() {
        tablaVisitas.setItems(FXCollections.observableArrayList(mascota.getVisitas()));
        if (mascota.getUltimaVisita() == null) {
            lblUltimaVisita.setText("Sin visitas");
        } else {
            lblUltimaVisita.setText(mascota.getUltimaVisita().toString());
        }
        lblTotales.setText("Total facturado: " + String.format("%.2f €", mascota.getTotalFacturado()));
    }

    @FXML
    private void cerrar() {
        ((Stage) btnCerrar.getScene().getWindow()).close();
    }
}
