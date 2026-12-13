package com.example.josue_herrera_proyecto.modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Objects;

public class Boleto implements Pagable {

    private String numeroBoleto;
    private Pasajero pasajero;
    private Ruta ruta;
    private LocalDate fechaCompra;

    public Boleto(
            String numeroBoleto,
            Pasajero pasajero,
            Ruta ruta) {

        this(
                numeroBoleto,
                pasajero,
                ruta,
                LocalDate.now()
        );
    }

    public Boleto(
            String numeroBoleto,
            Pasajero pasajero,
            Ruta ruta,
            LocalDate fechaCompra) {

        if (numeroBoleto == null
                || numeroBoleto.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El número de boleto no puede estar vacío."
            );
        }

        if (pasajero == null) {
            throw new IllegalArgumentException(
                    "El pasajero no puede ser nulo."
            );
        }

        if (ruta == null) {
            throw new IllegalArgumentException(
                    "La ruta no puede ser nula."
            );
        }

        if (fechaCompra == null) {
            throw new IllegalArgumentException(
                    "La fecha de compra no puede ser nula."
            );
        }

        this.numeroBoleto =
                numeroBoleto.trim().toUpperCase();

        this.pasajero = pasajero;
        this.ruta = ruta;
        this.fechaCompra = fechaCompra;
    }

    public String getNumeroBoleto() {
        return numeroBoleto;
    }

    public Pasajero getPasajero() {
        return pasajero;
    }

    public Ruta getRuta() {
        return ruta;
    }

    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    @Override
    public double getPrecioBase() {
        return ruta.getPrecioBase();
    }

    @Override
    public double obtenerPorcentajeDescuento() {
        return pasajero.getDescuento();
    }

    @Override
    public double calcularPrecioFinal() {

        double precioBase =
                getPrecioBase();

        double descuento =
                obtenerPorcentajeDescuento();

        return precioBase
                - (precioBase * descuento / 100.0);
    }

    public String obtenerInformacion() {

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern("dd/MM/yyyy");

        return "Boleto: " + numeroBoleto
                + "\nPasajero: " + pasajero.getNombre()
                + "\nRuta: " + ruta.getCodigo()
                + "\nFecha: " + fechaCompra.format(formato)
                + "\nPrecio base: $"
                + String.format("%.2f", getPrecioBase())
                + "\nDescuento: "
                + obtenerPorcentajeDescuento() + "%"
                + "\nPrecio final: $"
                + String.format("%.2f", calcularPrecioFinal());
    }

    @Override
    public String toString() {
        return numeroBoleto
                + " - "
                + pasajero.getNombre()
                + " - "
                + ruta.getCodigo();
    }

    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (!(obj instanceof Boleto)) {
            return false;
        }

        Boleto boleto = (Boleto) obj;

        return Objects.equals(
                numeroBoleto,
                boleto.numeroBoleto
        );
    }

    @Override
    public int hashCode() {
        return Objects.hash(numeroBoleto);
    }
}