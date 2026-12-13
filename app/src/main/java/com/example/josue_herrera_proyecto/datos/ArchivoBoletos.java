package com.example.josue_herrera_proyecto.datos;

import android.content.Context;

import com.example.josue_herrera_proyecto.excepciones.BoletoDuplicadoException;
import com.example.josue_herrera_proyecto.gestores.GestorBoletos;
import com.example.josue_herrera_proyecto.gestores.GestorPasajeros;
import com.example.josue_herrera_proyecto.gestores.GestorRutas;
import com.example.josue_herrera_proyecto.modelo.Boleto;
import com.example.josue_herrera_proyecto.modelo.Pasajero;
import com.example.josue_herrera_proyecto.modelo.Ruta;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;

public class ArchivoBoletos {

    private static final String NOMBRE_ARCHIVO =
            "boletos.txt";

    private final Context context;

    public ArchivoBoletos(Context context) {
        this.context = context;
    }

    public void guardarBoletos(
            GestorBoletos gestor)
            throws Exception {

        FileOutputStream fos =
                context.openFileOutput(
                        NOMBRE_ARCHIVO,
                        Context.MODE_PRIVATE
                );

        for (Boleto boleto :
                gestor.listarBoletos()) {

            String linea =
                    boleto.getNumeroBoleto() + "|"
                            + boleto.getPasajero().getCedula() + "|"
                            + boleto.getRuta().getCodigo() + "|"
                            + boleto.getFechaCompra().toString()
                            + "\n";

            fos.write(
                    linea.getBytes(
                            StandardCharsets.UTF_8
                    )
            );
        }

        fos.close();
    }

    public void cargarBoletos(
            GestorBoletos gestorBoletos,
            GestorPasajeros gestorPasajeros,
            GestorRutas gestorRutas)
            throws Exception {

        try {

            FileInputStream fis =
                    context.openFileInput(
                            NOMBRE_ARCHIVO
                    );

            BufferedReader reader =
                    new BufferedReader(
                            new InputStreamReader(
                                    fis,
                                    StandardCharsets.UTF_8
                            )
                    );

            String linea;

            while ((linea = reader.readLine()) != null) {

                String[] datos =
                        linea.split("\\|", -1);

                if (datos.length != 4) {
                    continue;
                }

                String numeroBoleto = datos[0];
                String cedulaPasajero = datos[1];
                String codigoRuta = datos[2];

                LocalDate fechaCompra =
                        LocalDate.parse(datos[3]);

                Pasajero pasajero =
                        gestorPasajeros.buscarPasajero(
                                cedulaPasajero
                        );

                Ruta ruta =
                        gestorRutas.buscarRuta(
                                codigoRuta
                        );

                if (pasajero == null
                        || ruta == null) {

                    continue;
                }

                Boleto boleto =
                        new Boleto(
                                numeroBoleto,
                                pasajero,
                                ruta,
                                fechaCompra
                        );

                try {

                    gestorBoletos
                            .registrarBoletoCargado(
                                    boleto
                            );

                } catch (BoletoDuplicadoException e) {

                    // Si ya estaba cargado,
                    // simplemente se ignora.
                }
            }

            reader.close();

        } catch (java.io.FileNotFoundException e) {

            // Primera ejecución:
            // boletos.txt todavía no existe.
        }
    }
}