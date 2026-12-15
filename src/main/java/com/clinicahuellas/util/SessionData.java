package com.clinicahuellas.util;

import com.clinicahuellas.model.Mascota;
import com.clinicahuellas.service.MascotaService;

public class SessionData {

    private static MascotaService servicio;
    private static Mascota mascotaSeleccionada;

    public static MascotaService getServicio() {
        return servicio;
    }

    public static void setServicio(MascotaService servicio) {
        SessionData.servicio = servicio;
    }

    public static Mascota getMascotaSeleccionada() {
        return mascotaSeleccionada;
    }

    public static void setMascotaSeleccionada(Mascota mascotaSeleccionada) {
        SessionData.mascotaSeleccionada = mascotaSeleccionada;
    }
}
