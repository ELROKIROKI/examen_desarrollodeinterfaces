package com.clinicahuellas.dao;

import java.util.ArrayList;
import java.util.List;

import com.clinicahuellas.model.Mascota;

public class MascotaDaoMemoria implements MascotaDao {

    private List<Mascota> mascotas = new ArrayList<>();
    private int ultimoIdMascota = 0;
    private int ultimoIdVisita = 0;

    @Override
    public List<Mascota> listar() {
        return new ArrayList<>(mascotas);
    }

    @Override
    public void guardar(Mascota mascota) {
        mascotas.add(mascota);
    }

    @Override
    public void eliminar(Mascota mascota) {
        mascotas.remove(mascota);
    }

    @Override
    public int siguienteIdMascota() {
        ultimoIdMascota++;
        return ultimoIdMascota;
    }

    @Override
    public int siguienteIdVisita() {
        ultimoIdVisita++;
        return ultimoIdVisita;
    }
}
