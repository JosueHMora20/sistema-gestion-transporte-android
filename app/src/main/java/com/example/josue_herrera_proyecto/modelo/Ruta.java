package com.example.josue_herrera_proyecto.modelo;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Ruta {

    private String codigo;
    private String origen;
    private String destino;

    private List<String> paradasIntermedias;

    private double precioBase;

    private Bus busAsignado;

    public Ruta(
            String codigo,
            String origen,
            String destino,
            double precioBase) {

        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El código de ruta no puede estar vacío."
            );
        }

        if (origen == null || origen.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El origen no puede estar vacío."
            );
        }

        if (destino == null || destino.trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "El destino no puede estar vacío."
            );
        }

        if (precioBase < 0) {
            throw new IllegalArgumentException(
                    "El precio base no puede ser negativo."
            );
        }

        this.codigo = codigo.trim().toUpperCase();
        this.origen = origen.trim();
        this.destino = destino.trim();
        this.precioBase = precioBase;

        this.paradasIntermedias = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public Bus getBusAsignado() {
        return busAsignado;
    }

    public List<String> getParadasIntermedias() {
        return new ArrayList<>(paradasIntermedias);
    }

    public void modificarPrecio(double nuevoPrecio) {

        if (nuevoPrecio < 0) {
            throw new IllegalArgumentException(
                    "El precio no puede ser negativo."
            );
        }

        this.precioBase = nuevoPrecio;
    }

    public void agregarParada(String parada) {

        if (parada != null
                && !parada.trim().isEmpty()) {

            paradasIntermedias.add(
                    parada.trim()
            );
        }
    }

    public void eliminarParada(String parada) {
        paradasIntermedias.remove(parada);
    }

    public void asignarBus(Bus bus) {

        if (bus == null) {
            throw new IllegalArgumentException(
                    "El bus no puede ser nulo."
            );
        }

        this.busAsignado = bus;
    }

    public boolean tieneBusAsignado() {
        return busAsignado != null;
    }

    public String obtenerDetalle() {

        String bus;

        if (tieneBusAsignado()) {
            bus = busAsignado.toString();
        } else {
            bus = "Sin asignar";
        }

        return "Ruta: " + codigo
                + "\nOrigen: " + origen
                + "\nDestino: " + destino
                + "\nParadas: " + paradasIntermedias
                + "\nPrecio base: $" + precioBase
                + "\nBus: " + bus;
    }

    @Override
    public String toString() {
        return codigo
                + " - "
                + origen
                + "  -> "
                + destino;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Ruta)) {
            return false;
        }

        Ruta ruta = (Ruta) obj;

        return Objects.equals(
                codigo,
                ruta.codigo
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }
}