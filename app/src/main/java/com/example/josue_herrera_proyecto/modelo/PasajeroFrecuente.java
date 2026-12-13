package com.example.josue_herrera_proyecto.modelo;

/**
 * Pasajero frecuente.
 * Recibe un descuento del 10%.
 */
public class PasajeroFrecuente extends Pasajero {

    private static final double DESCUENTO = 10.0;

    public PasajeroFrecuente(String cedula, String nombre, String telefono) {
        super(cedula, nombre, telefono);
    }

    @Override
    public String getTipoPasajero() {
        return "Frecuente";
    }

    @Override
    public double getDescuento() {
        return DESCUENTO;
    }
}
