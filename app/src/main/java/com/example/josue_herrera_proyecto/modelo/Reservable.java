package com.example.josue_herrera_proyecto.modelo;

import com.example.josue_herrera_proyecto.excepciones.CapacidadExcedidaException;

public interface Reservable {

    boolean reservarAsiento()
            throws CapacidadExcedidaException;

    boolean liberarAsiento();

    int obtenerAsientosDisponibles();

    boolean estaLleno();
}