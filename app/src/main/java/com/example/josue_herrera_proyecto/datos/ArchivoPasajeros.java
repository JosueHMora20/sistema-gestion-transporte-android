package com.example.josue_herrera_proyecto.datos;

import android.content.Context;

import com.example.josue_herrera_proyecto.excepciones.PasajeroDuplicadoException;
import com.example.josue_herrera_proyecto.gestores.GestorPasajeros;
import com.example.josue_herrera_proyecto.modelo.Pasajero;
import com.example.josue_herrera_proyecto.modelo.PasajeroEventual;
import com.example.josue_herrera_proyecto.modelo.PasajeroFrecuente;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;

public class ArchivoPasajeros {

    private static final String NOMBRE_ARCHIVO = "pasajeros.txt";

    private final Context context;

    public ArchivoPasajeros(Context context) {
        this.context = context;
    }

    public void guardarPasajeros(GestorPasajeros gestor) throws Exception {

        FileOutputStream fos =
                context.openFileOutput(
                        NOMBRE_ARCHIVO,
                        Context.MODE_PRIVATE
                );

        for (Pasajero pasajero : gestor.listarPasajeros()) {

            String linea =
                    pasajero.getCedula() + "|"
                            + pasajero.getNombre() + "|"
                            + pasajero.getTelefono() + "|"
                            + pasajero.getTipoPasajero()
                            + "\n";

            fos.write(
                    linea.getBytes(StandardCharsets.UTF_8)
            );
        }

        fos.close();
    }

    public void cargarPasajeros(GestorPasajeros gestor) throws Exception {

        try {

            FileInputStream fis =
                    context.openFileInput(NOMBRE_ARCHIVO);

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    fis,
                                    StandardCharsets.UTF_8
                            )
                    );

            String linea;

            while ((linea = reader.readLine()) != null) {

                String[] datos = linea.split("\\|");

                if (datos.length != 4) {
                    continue;
                }

                String cedula = datos[0];
                String nombre = datos[1];
                String telefono = datos[2];
                String tipo = datos[3];

                Pasajero pasajero;

                if (tipo.equalsIgnoreCase("Frecuente")) {

                    pasajero =
                            new PasajeroFrecuente(
                                    cedula,
                                    nombre,
                                    telefono
                            );

                } else {

                    pasajero =
                            new PasajeroEventual(
                                    cedula,
                                    nombre,
                                    telefono
                            );
                }

                try {

                    gestor.registrarPasajero(pasajero);

                } catch (PasajeroDuplicadoException e) {

                    // Si ya estaba cargado, se ignora.
                }
            }

            reader.close();

        } catch (java.io.FileNotFoundException e) {

            // La primera vez que se ejecuta la app
            // todavía no existe pasajeros.txt.
        }
    }
}