package com.example.josue_herrera_proyecto.gestores;

import com.example.josue_herrera_proyecto.excepciones.RutaDuplicadaException;
import com.example.josue_herrera_proyecto.excepciones.RutaNoEncontradaException;
import com.example.josue_herrera_proyecto.modelo.Ruta;

import java.util.ArrayList;
import java.util.List;

public class GestorRutas {

    private final List<Ruta> rutas;

    public GestorRutas() {
        rutas = new ArrayList<>();
    }

    public void registrarRuta(Ruta ruta)
            throws RutaDuplicadaException {

        if (ruta == null) {
            throw new IllegalArgumentException(
                    "La ruta que se intenta registrar es nula."
            );
        }

        if (existeRuta(ruta.getCodigo())) {
            throw new RutaDuplicadaException(
                    "Ya existe una ruta con código "
                            + ruta.getCodigo() + "."
            );
        }

        rutas.add(ruta);
    }

    public Ruta buscarRuta(String codigo) {

        if (codigo == null) {
            return null;
        }

        for (Ruta ruta : rutas) {

            if (ruta.getCodigo().equalsIgnoreCase(codigo)) {
                return ruta;
            }
        }

        return null;
    }

    public Ruta obtenerRuta(String codigo)
            throws RutaNoEncontradaException {

        Ruta ruta = buscarRuta(codigo);

        if (ruta == null) {
            throw new RutaNoEncontradaException(
                    "No existe una ruta con código "
                            + codigo + "."
            );
        }

        return ruta;
    }

    public boolean existeRuta(String codigo) {
        return buscarRuta(codigo) != null;
    }

    public List<Ruta> listarRutas() {
        return new ArrayList<>(rutas);
    }
}