package com.clinicahuellas.model;

import java.time.LocalDate;

public class Visita {

    private int id;
    private LocalDate fecha;
    private String motivo;
    private double importe;

    public Visita(int id, LocalDate fecha, String motivo, double importe) {
        this.id = id;
        this.fecha = fecha;
        this.motivo = motivo;
        this.importe = importe;
    }

    public int getId() {
        return id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public String getMotivo() {
        return motivo;
    }

    public double getImporte() {
        return importe;
    }
}
