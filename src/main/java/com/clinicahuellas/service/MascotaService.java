package com.clinicahuellas.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.clinicahuellas.dao.MascotaDao;
import com.clinicahuellas.model.Mascota;
import com.clinicahuellas.model.Visita;

public class MascotaService {

    public static final List<String> ESPECIES = List.of("Perro", "Gato", "Conejo", "Ave", "Otro");

    private MascotaDao dao;

    public MascotaService(MascotaDao dao) {
        this.dao = dao;
    }

    public List<Mascota> listar() {
        return dao.listar();
    }

    public List<Mascota> buscar(String texto, String especie) {
        List<Mascota> resultado = new ArrayList<>();
        for (Mascota mascota : dao.listar()) {
            boolean coincideNombre = mascota.getNombre().toLowerCase().contains(texto.trim().toLowerCase());
            boolean coincideEspecie = especie == null || especie.equals("Todas") || mascota.getEspecie().equals(especie);
            if (coincideNombre && coincideEspecie) {
                resultado.add(mascota);
            }
        }
        return resultado;
    }

    public Mascota agregarMascota(String nombre, String especie, LocalDate fechaNacimiento, String dueno, String telefono) {
        Mascota mascota = new Mascota(dao.siguienteIdMascota(), nombre, especie, fechaNacimiento, dueno, telefono);
        dao.guardar(mascota);
        return mascota;
    }

    public void eliminarMascota(Mascota mascota) {
        dao.eliminar(mascota);
    }

    public void registrarVisita(Mascota mascota, LocalDate fecha, String motivo, double importe) {
        mascota.agregarVisita(new Visita(dao.siguienteIdVisita(), fecha, motivo, importe));
    }

    public int contarPorEspecie(String especie) {
        int total = 0;
        for (Mascota mascota : dao.listar()) {
            if (mascota.getEspecie().equals(especie)) {
                total++;
            }
        }
        return total;
    }

    public double totalFacturado() {
        double total = 0;
        for (Mascota mascota : dao.listar()) {
            total += mascota.getTotalFacturado();
        }
        return total;
    }

    public void cargarDatosEjemplo() {
        Mascota toby = agregarMascota("Toby", "Perro", LocalDate.of(2018, 3, 12), "Marta López", "600111222");
        registrarVisita(toby, LocalDate.of(2025, 10, 2), "Vacunación", 35);
        registrarVisita(toby, LocalDate.of(2026, 3, 15), "Revisión", 25);
        registrarVisita(toby, LocalDate.of(2026, 11, 20), "Limpieza dental", 80);

        Mascota luna = agregarMascota("Luna", "Gato", LocalDate.of(2020, 7, 1), "Carlos Ruiz", "611222333");
        registrarVisita(luna, LocalDate.of(2026, 2, 10), "Esterilización", 120);
        registrarVisita(luna, LocalDate.of(2026, 9, 5), "Revisión", 25);

        Mascota rocky = agregarMascota("Rocky", "Perro", LocalDate.of(2021, 1, 20), "Lucía Pérez", "622333444");
        registrarVisita(rocky, LocalDate.of(2026, 6, 18), "Vacunación", 35);

        agregarMascota("Misi", "Gato", LocalDate.of(2019, 11, 5), "Ana Gómez", "633444555");

        Mascota nube = agregarMascota("Nube", "Conejo", LocalDate.of(2023, 4, 14), "Pablo Díaz", "644555666");
        registrarVisita(nube, LocalDate.of(2026, 5, 22), "Revisión", 20);

        agregarMascota("Kiwi", "Ave", LocalDate.of(2022, 9, 30), "Sofía Martín", "655666777");

        Mascota bruno = agregarMascota("Bruno", "Perro", LocalDate.of(2016, 8, 8), "Javier Torres", "666777888");
        registrarVisita(bruno, LocalDate.of(2026, 12, 1), "Cirugía", 250);
    }
}
