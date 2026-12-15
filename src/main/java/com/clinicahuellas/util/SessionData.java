package com.clinicahuellas.util;

import com.clinicahuellas.service.MascotaService;

public class SessionData {

    private static MascotaService servicio;

    public static MascotaService getServicio() {
        return servicio;
    }

    public static void setServicio(MascotaService servicio) {
        SessionData.servicio = servicio;
    }
}
