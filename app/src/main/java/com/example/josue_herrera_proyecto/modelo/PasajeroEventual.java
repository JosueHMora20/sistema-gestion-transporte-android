package com.example.josue_herrera_proyecto.modelo;

/**
 * Pasajero eventual.
 * No recibe descuento.
 */
public class PasajeroEventual extends Pasajero {

    private static final double DESCUENTO = 0.0;

    public PasajeroEventual(String cedula, String nombre, String telefono) {
        super(cedula, nombre, telefono);
    }

    @Override
    public String getTipoPasajero() {
        return "Eventual";
    }

    @Override
    public double getDescuento() {
        return DESCUENTO;
    }
}