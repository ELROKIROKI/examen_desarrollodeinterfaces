package com.clinicahuellas.model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Mascota {

    private int id;
    private String nombre;
    private String especie;
    private LocalDate fechaNacimiento;
    private String nombreDueno;
    private String telefonoDueno;
    private LocalDate ultimaVisita;
    private List<Visita> visitas = new ArrayList<>();

    public Mascota(int id, String nombre, String especie, LocalDate fechaNacimiento, String nombreDueno, String telefonoDueno) {
        this.id = id;
        this.nombre = nombre;
        this.especie = especie;
        this.fechaNacimiento = fechaNacimiento;
        this.nombreDueno = nombreDueno;
        this.telefonoDueno = telefonoDueno;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public String getNombreDueno() {
        return nombreDueno;
    }

    public String getTelefonoDueno() {
        return telefonoDueno;
    }

    public LocalDate getUltimaVisita() {
        return ultimaVisita;
    }

    public List<Visita> getVisitas() {
        return visitas;
    }

    public void agregarVisita(Visita visita) {
        visitas.add(visita);
        if (ultimaVisita == null || visita.getFecha().isAfter(ultimaVisita)) {
            ultimaVisita = visita.getFecha();
        }
    }

    public int getNumeroVisitas() {
        return visitas.size();
    }

    public double getTotalFacturado() {
        double total = 0;
        for (Visita visita : visitas) {
            total += visita.getImporte();
        }
        return total;
    }
}
