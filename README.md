# Clínica Huellas

Aplicación de escritorio JavaFX para gestionar las mascotas de la clínica veterinaria y sus visitas.
Examen de Desarrollo de Interfaces, 2º DAM, CESUR Málaga Este.

Autor: Samuel Aguilar Gallardo

## Requisitos

- JDK 17 o superior
- Maven 3.8 o superior

## Cómo ejecutarla

```
mvn clean javafx:run
```

Los datos no se guardan: la aplicación arranca con mascotas de ejemplo y los cambios se pierden al cerrarla.

## Estructura del proyecto

```
src/main/java/com/clinicahuellas
    App.java            arranque de la aplicación
    model/              Mascota y Visita
    dao/                acceso a los datos (en memoria)
    service/            lógica de negocio
    controller/         un controlador por ventana
    util/               datos compartidos entre ventanas y apertura de ventanas
src/main/resources/com/clinicahuellas
    *.fxml              una vista por ventana
    estilo.css          manual de estilo
    logo.png            logo de la clínica
```

## Arquitectura

Vista (FXML) → Controlador → Servicio → DAO → datos en memoria.
Los controladores solo manejan la interfaz; el servicio tiene las reglas y el DAO guarda las listas en memoria.
