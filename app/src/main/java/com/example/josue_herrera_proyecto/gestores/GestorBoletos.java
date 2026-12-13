package com.example.josue_herrera_proyecto.gestores;

import com.example.josue_herrera_proyecto.excepciones.BoletoDuplicadoException;
import com.example.josue_herrera_proyecto.excepciones.CapacidadExcedidaException;
import com.example.josue_herrera_proyecto.excepciones.PasajeroNoRegistradoException;
import com.example.josue_herrera_proyecto.excepciones.RutaNoEncontradaException;
import com.example.josue_herrera_proyecto.excepciones.RutaSinBusException;
import com.example.josue_herrera_proyecto.modelo.Boleto;
import com.example.josue_herrera_proyecto.modelo.Pasajero;
import com.example.josue_herrera_proyecto.modelo.Ruta;

import java.util.ArrayList;
import java.util.List;

public class GestorBoletos {

    private final List<Boleto> boletos;

    private final GestorPasajeros gestorPasajeros;
    private final GestorRutas gestorRutas;

    public GestorBoletos(
            GestorPasajeros gestorPasajeros,
            GestorRutas gestorRutas) {

        this.gestorPasajeros = gestorPasajeros;
        this.gestorRutas = gestorRutas;
        this.boletos = new ArrayList<>();
    }

    public Boleto venderBoleto(
            String numeroBoleto,
            String cedulaPasajero,
            String codigoRuta)

            throws BoletoDuplicadoException,
            PasajeroNoRegistradoException,
            RutaNoEncontradaException,
            RutaSinBusException,
            CapacidadExcedidaException {

        if (numeroBoleto == null
                || numeroBoleto.trim().isEmpty()) {

            throw new IllegalArgumentException(
                    "El número de boleto no puede estar vacío."
            );
        }

        if (existeBoleto(numeroBoleto)) {

            throw new BoletoDuplicadoException(
                    "Ya existe el boleto "
                            + numeroBoleto + "."
            );
        }

        Pasajero pasajero =
                gestorPasajeros.buscarPasajero(
                        cedulaPasajero
                );

        if (pasajero == null) {

            throw new PasajeroNoRegistradoException(
                    "El pasajero no está registrado."
            );
        }

        Ruta ruta =
                gestorRutas.obtenerRuta(
                        codigoRuta
                );

        if (!ruta.tieneBusAsignado()) {

            throw new RutaSinBusException(
                    "La ruta "
                            + ruta.getCodigo()
                            + " no tiene un bus asignado."
            );
        }

        Boleto boleto = new Boleto(
                numeroBoleto,
                pasajero,
                ruta
        );

        ruta.getBusAsignado().reservarAsiento();

        boletos.add(boleto);

        return boleto;
    }

    public void registrarBoletoCargado(
            Boleto boleto)
            throws BoletoDuplicadoException {

        if (boleto == null) {
            throw new IllegalArgumentException(
                    "El boleto no puede ser nulo."
            );
        }

        if (existeBoleto(
                boleto.getNumeroBoleto())) {

            throw new BoletoDuplicadoException(
                    "El boleto ya está cargado."
            );
        }

        boletos.add(boleto);
    }

    public Boleto buscarBoleto(
            String numeroBoleto) {

        if (numeroBoleto == null) {
            return null;
        }

        for (Boleto boleto : boletos) {

            if (boleto.getNumeroBoleto()
                    .equalsIgnoreCase(numeroBoleto)) {

                return boleto;
            }
        }

        return null;
    }

    public boolean existeBoleto(
            String numeroBoleto) {

        return buscarBoleto(numeroBoleto) != null;
    }

    public List<Boleto> listarBoletos() {

        return new ArrayList<>(boletos);
    }
}