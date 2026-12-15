package com.clinicahuellas.dao;

import java.util.List;

import com.clinicahuellas.model.Mascota;

public interface MascotaDao {

    List<Mascota> listar();

    void guardar(Mascota mascota);

    void eliminar(Mascota mascota);

    int siguienteIdMascota();

    int siguienteIdVisita();
}
