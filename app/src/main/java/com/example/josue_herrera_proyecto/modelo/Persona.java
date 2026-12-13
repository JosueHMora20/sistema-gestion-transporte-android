package com.example.josue_herrera_proyecto.modelo;

import com.example.josue_herrera_proyecto.utilidades.ValidacionUtils;

import java.util.Objects;

public abstract class Persona {

    private String cedula;
    private String nombre;
    private String telefono;

    public Persona(String cedula, String nombre, String telefono) {

        if (!ValidacionUtils.esCedula(cedula)) {
            throw new IllegalArgumentException(
                    "La cedula debe tener exactamente 10 digitos numericos."
            );
        }

        if (!ValidacionUtils.esNombre(nombre)) {
            throw new IllegalArgumentException(
                    "El nombre solo puede contener letras."
            );
        }

        if (!ValidacionUtils.esTelefono(telefono)) {
            throw new IllegalArgumentException(
                    "El telefono debe tener exactamente 10 digitos."
            );
        }

        this.cedula = cedula.trim();
        this.nombre = nombre.trim();
        this.telefono = telefono.trim();
    }

    public String getCedula() {
        return cedula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {

        if (!ValidacionUtils.esTelefono(telefono)) {
            throw new IllegalArgumentException(
                    "El telefono debe tener exactamente 10 digitos."
            );
        }

        this.telefono = telefono.trim();
    }

    public abstract String obtenerInformacion();

    @Override
    public String toString() {
        return nombre + " - " + cedula;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Persona)) {
            return false;
        }

        Persona persona = (Persona) obj;

        return Objects.equals(
                cedula,
                persona.cedula
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(cedula);
    }
}
