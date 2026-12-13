package com.example.josue_herrera_proyecto.modelo;

/**
 * Clase abstracta Pasajero.
 *
 * Se aplica polimorfismo mediante las subclases
 * PasajeroFrecuente y PasajeroEventual.
 */
public abstract class Pasajero extends Persona {

    public Pasajero(String cedula, String nombre, String telefono) {
        super(cedula, nombre, telefono);
    }

    /**
     * Cada subclase indica su tipo.
     */
    public abstract String getTipoPasajero();

    /**
     * Porcentaje de descuento del pasajero.
     */
    public abstract double getDescuento();

    @Override
    public String obtenerInformacion() {
        return "Cedula: " + getCedula()
                + "\nNombre: " + getNombre()
                + "\nTelefono: " + getTelefono()
                + "\nTipo: " + getTipoPasajero()
                + "\nDescuento: " + getDescuento() + "%";
    }
}