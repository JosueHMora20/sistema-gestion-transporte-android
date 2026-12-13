package com.example.josue_herrera_proyecto.modelo;

public interface Pagable {

    double getPrecioBase();

    double calcularPrecioFinal();

    double obtenerPorcentajeDescuento();
}