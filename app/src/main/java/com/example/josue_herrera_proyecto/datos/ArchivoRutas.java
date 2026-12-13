package com.example.josue_herrera_proyecto.datos;

import android.content.Context;

import com.example.josue_herrera_proyecto.excepciones.RutaDuplicadaException;
import com.example.josue_herrera_proyecto.gestores.GestorRutas;
import com.example.josue_herrera_proyecto.modelo.Bus;
import com.example.josue_herrera_proyecto.modelo.Ruta;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;

public class ArchivoRutas {

    private static final String NOMBRE_ARCHIVO = "rutas.txt";

    private final Context context;

    public ArchivoRutas(Context context) {
        this.context = context;
    }

    public void guardarRutas(GestorRutas gestor)
            throws Exception {

        FileOutputStream fos =
                context.openFileOutput(
                        NOMBRE_ARCHIVO,
                        Context.MODE_PRIVATE
                );

        for (Ruta ruta : gestor.listarRutas()) {

            String paradas =
                    convertirParadasATexto(
                            ruta.getParadasIntermedias()
                    );

            String placaBus = "";
            int capacidadBus = 0;
            int ocupados = 0;

            if (ruta.tieneBusAsignado()) {

                Bus bus = ruta.getBusAsignado();

                placaBus = bus.getPlaca();
                capacidadBus = bus.getCapacidadMaxima();
                ocupados = bus.getAsientosOcupados();
            }

            String linea =
                    ruta.getCodigo() + "|"
                            + ruta.getOrigen() + "|"
                            + ruta.getDestino() + "|"
                            + ruta.getPrecioBase() + "|"
                            + paradas + "|"
                            + placaBus + "|"
                            + capacidadBus + "|"
                            + ocupados
                            + "\n";

            fos.write(
                    linea.getBytes(StandardCharsets.UTF_8)
            );
        }

        fos.close();
    }

    public void cargarRutas(GestorRutas gestor)
            throws Exception {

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

                String[] datos =
                        linea.split("\\|", -1);

                if (datos.length != 8) {
                    continue;
                }

                String codigo = datos[0];
                String origen = datos[1];
                String destino = datos[2];

                double precio =
                        Double.parseDouble(datos[3]);

                String paradas = datos[4];

                String placaBus = datos[5];

                int capacidadBus =
                        Integer.parseInt(datos[6]);

                int ocupados =
                        Integer.parseInt(datos[7]);

                Ruta ruta = new Ruta(
                        codigo,
                        origen,
                        destino,
                        precio
                );

                agregarParadas(
                        ruta,
                        paradas
                );

                if (!placaBus.trim().isEmpty()
                        && capacidadBus > 0) {

                    Bus bus = new Bus(
                            placaBus,
                            capacidadBus,
                            ocupados
                    );

                    ruta.asignarBus(bus);
                }

                try {

                    gestor.registrarRuta(ruta);

                } catch (RutaDuplicadaException e) {

                    // Si la ruta ya estaba cargada,
                    // simplemente se ignora.
                }
            }

            reader.close();

        } catch (java.io.FileNotFoundException e) {

            // Primera ejecución:
            // rutas.txt todavía no existe.
        }
    }

    private String convertirParadasATexto(
            List<String> paradas) {

        StringBuilder texto =
                new StringBuilder();

        for (int i = 0; i < paradas.size(); i++) {

            texto.append(paradas.get(i));

            if (i < paradas.size() - 1) {
                texto.append(",");
            }
        }

        return texto.toString();
    }

    private void agregarParadas(
            Ruta ruta,
            String textoParadas) {

        if (textoParadas == null
                || textoParadas.trim().isEmpty()) {

            return;
        }

        String[] paradas =
                textoParadas.split(",");

        for (String parada : paradas) {

            ruta.agregarParada(
                    parada.trim()
            );
        }
    }
}