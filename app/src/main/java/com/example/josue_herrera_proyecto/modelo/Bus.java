package com.example.josue_herrera_proyecto.modelo;

import com.example.josue_herrera_proyecto.excepciones.CapacidadExcedidaException;

import java.util.Objects;

public class Bus implements Reservable {

    private String placa;
    private int capacidadMaxima;
    private int asientosOcupados;

    public Bus(String placa, int capacidadMaxima) {

        if (placa == null || placa.isBlank()) {
            throw new IllegalArgumentException(
                    "La placa no puede estar vacía."
            );
        }

        if (capacidadMaxima <= 0) {
            throw new IllegalArgumentException(
                    "La capacidad máxima debe ser mayor a cero."
            );
        }

        this.placa = placa.trim().toUpperCase();
        this.capacidadMaxima = capacidadMaxima;
        this.asientosOcupados = 0;
    }

    public Bus(
            String placa,
            int capacidadMaxima,
            int asientosOcupados) {

        this(placa, capacidadMaxima);

        if (asientosOcupados < 0
                || asientosOcupados > capacidadMaxima) {

            throw new IllegalArgumentException(
                    "La cantidad de asientos ocupados no es válida."
            );
        }

        this.asientosOcupados = asientosOcupados;
    }


    public String getPlaca() {
        return placa;
    }

    public int getCapacidadMaxima() {
        return capacidadMaxima;
    }

    public int getAsientosOcupados() {
        return asientosOcupados;
    }

    @Override
    public boolean reservarAsiento()
            throws CapacidadExcedidaException {

        if (estaLleno()) {

            throw new CapacidadExcedidaException(
                    "El bus con placa " + placa
                            + " está lleno. Capacidad máxima: "
                            + capacidadMaxima + "."
            );
        }

        asientosOcupados++;

        return true;
    }

    @Override
    public boolean liberarAsiento() {

        if (asientosOcupados == 0) {
            return false;
        }

        asientosOcupados--;

        return true;
    }

    @Override
    public int obtenerAsientosDisponibles() {
        return capacidadMaxima - asientosOcupados;
    }

    @Override
    public boolean estaLleno() {
        return asientosOcupados >= capacidadMaxima;
    }

    public double obtenerPorcentajeOcupacion() {

        return ((double) asientosOcupados
                / capacidadMaxima) * 100;
    }

    @Override
    public String toString() {

        return placa
                + " - Capacidad: "
                + capacidadMaxima;
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Bus)) {
            return false;
        }

        Bus bus = (Bus) obj;

        return Objects.equals(
                placa,
                bus.placa
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(placa);
    }
}