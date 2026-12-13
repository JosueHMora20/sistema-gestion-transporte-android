package com.example.josue_herrera_proyecto.gestores;

import com.example.josue_herrera_proyecto.excepciones.PasajeroDuplicadoException;
import com.example.josue_herrera_proyecto.modelo.Pasajero;

import java.util.ArrayList;
import java.util.List;

public class GestorPasajeros {

    private final List<Pasajero> pasajeros;

    public GestorPasajeros() {
        pasajeros = new ArrayList<>();
    }

    public void registrarPasajero(Pasajero pasajero)
            throws PasajeroDuplicadoException {

        if (pasajero == null) {
            throw new IllegalArgumentException(
                    "El pasajero que se intenta registrar es nulo."
            );
        }

        if (existePasajero(pasajero.getCedula())) {
            throw new PasajeroDuplicadoException(
                    "Ya existe un pasajero con cedula "
                            + pasajero.getCedula() + "."
            );
        }

        pasajeros.add(pasajero);
    }

    public Pasajero buscarPasajero(String cedula) {

        if (cedula == null) {
            return null;
        }

        for (Pasajero pasajero : pasajeros) {

            if (pasajero.getCedula().equalsIgnoreCase(cedula)) {
                return pasajero;
            }
        }

        return null;
    }

    public List<Pasajero> listarPasajeros() {
        return new ArrayList<>(pasajeros);
    }

    public boolean existePasajero(String cedula) {
        return buscarPasajero(cedula) != null;
    }
}