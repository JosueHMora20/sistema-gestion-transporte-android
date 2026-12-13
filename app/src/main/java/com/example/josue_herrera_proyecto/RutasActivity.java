package com.example.josue_herrera_proyecto;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;

import com.example.josue_herrera_proyecto.datos.ArchivoRutas;
import com.example.josue_herrera_proyecto.excepciones.RutaDuplicadaException;
import com.example.josue_herrera_proyecto.gestores.GestorRutas;
import com.example.josue_herrera_proyecto.modelo.Bus;
import com.example.josue_herrera_proyecto.modelo.Ruta;

import java.util.List;

public class RutasActivity extends AppCompatActivity {

    private EditText edtCodigoRuta;
    private EditText edtOrigenRuta;
    private EditText edtDestinoRuta;
    private EditText edtPrecioRuta;
    private EditText edtParadasRuta;

    private ImageButton btnVolverRutas;

    private EditText edtPlacaBus;
    private EditText edtCapacidadBus;

    private Button btnGuardarRuta;

    private TextView txtListaRutas;

    private GestorRutas gestorRutas;
    private ArchivoRutas archivoRutas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_rutas);

        conectarComponentes();

        gestorRutas = new GestorRutas();
        archivoRutas = new ArchivoRutas(this);

        cargarRutas();

        btnGuardarRuta.setOnClickListener(
                v -> guardarRuta()
        );

        btnVolverRutas.setOnClickListener(
                v -> finish()
        );
    }

    private void conectarComponentes() {

        edtCodigoRuta =
                findViewById(R.id.edtCodigoRuta);

        edtOrigenRuta =
                findViewById(R.id.edtOrigenRuta);

        edtDestinoRuta =
                findViewById(R.id.edtDestinoRuta);

        edtPrecioRuta =
                findViewById(R.id.edtPrecioRuta);

        edtParadasRuta =
                findViewById(R.id.edtParadasRuta);

        edtPlacaBus =
                findViewById(R.id.edtPlacaBus);

        edtCapacidadBus =
                findViewById(R.id.edtCapacidadBus);

        btnGuardarRuta =
                findViewById(R.id.btnGuardarRuta);

        btnVolverRutas =
                findViewById(R.id.btnVolverRutas);

        txtListaRutas =
                findViewById(R.id.txtListaRutas);
    }

    private void guardarRuta() {

        String codigo =
                edtCodigoRuta.getText().toString().trim();

        String origen =
                edtOrigenRuta.getText().toString().trim();

        String destino =
                edtDestinoRuta.getText().toString().trim();

        String textoPrecio =
                edtPrecioRuta.getText().toString().trim();

        String textoParadas =
                edtParadasRuta.getText().toString().trim();

        String placa =
                edtPlacaBus.getText().toString().trim();

        String textoCapacidad =
                edtCapacidadBus.getText().toString().trim();

        if (codigo.isEmpty()
                || origen.isEmpty()
                || destino.isEmpty()
                || textoPrecio.isEmpty()
                || placa.isEmpty()
                || textoCapacidad.isEmpty()) {

            Toast.makeText(
                    this,
                    "Complete todos los campos obligatorios",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        try {

            // Permite escribir 12.50 o 12,50.
            textoPrecio = textoPrecio.replace(",", ".");

            double precio =
                    Double.parseDouble(textoPrecio);

            int capacidad =
                    Integer.parseInt(textoCapacidad);

            Ruta ruta = new Ruta(
                    codigo,
                    origen,
                    destino,
                    precio
            );

            Bus bus = new Bus(
                    placa,
                    capacidad
            );

            ruta.asignarBus(bus);

            agregarParadas(
                    ruta,
                    textoParadas
            );

            gestorRutas.registrarRuta(ruta);

            archivoRutas.guardarRutas(
                    gestorRutas
            );

            Toast.makeText(
                    this,
                    "Ruta registrada correctamente",
                    Toast.LENGTH_SHORT
            ).show();

            limpiarCampos();

            mostrarRutas();

        } catch (RutaDuplicadaException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (NumberFormatException e) {

            Toast.makeText(
                    this,
                    "El precio y la capacidad deben ser números válidos",
                    Toast.LENGTH_LONG
            ).show();

        } catch (IllegalArgumentException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Error al guardar la ruta",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void agregarParadas(
            Ruta ruta,
            String textoParadas) {

        if (textoParadas.isEmpty()) {
            return;
        }

        String[] paradas =
                textoParadas.split(",");

        for (String parada : paradas) {

            if (!parada.trim().isEmpty()) {

                ruta.agregarParada(
                        parada.trim()
                );
            }
        }
    }

    private void cargarRutas() {

        try {

            archivoRutas.cargarRutas(
                    gestorRutas
            );

            mostrarRutas();

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Error al cargar las rutas",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void mostrarRutas() {

        List<Ruta> rutas =
                gestorRutas.listarRutas();

        if (rutas.isEmpty()) {

            txtListaRutas.setText(
                    "Todavía no hay rutas registradas."
            );

            return;
        }

        StringBuilder texto =
                new StringBuilder();

        int numero = 1;

        for (Ruta ruta : rutas) {

            texto.append(numero)
                    .append(". ")
                    .append(ruta.getCodigo())
                    .append(" - ")
                    .append(ruta.getOrigen())
                    .append("  ->  ")
                    .append(ruta.getDestino())
                    .append("\n");

            texto.append("Precio: $")
                    .append(ruta.getPrecioBase())
                    .append("\n");

            if (ruta.getParadasIntermedias().isEmpty()) {

                texto.append("Paradas: Ninguna\n");

            } else {

                texto.append("Paradas: ")
                        .append(ruta.getParadasIntermedias())
                        .append("\n");
            }

            if (ruta.tieneBusAsignado()) {

                Bus bus =
                        ruta.getBusAsignado();

                texto.append("Bus: ")
                        .append(bus.getPlaca())
                        .append("\n");

                texto.append("Capacidad: ")
                        .append(bus.getCapacidadMaxima())
                        .append("\n");

                texto.append("Asientos disponibles: ")
                        .append(bus.obtenerAsientosDisponibles())
                        .append("\n");
            }

            texto.append("\n");

            numero++;
        }

        txtListaRutas.setText(
                texto.toString()
        );
    }

    private void limpiarCampos() {

        edtCodigoRuta.setText("");
        edtOrigenRuta.setText("");
        edtDestinoRuta.setText("");
        edtPrecioRuta.setText("");
        edtParadasRuta.setText("");
        edtPlacaBus.setText("");
        edtCapacidadBus.setText("");

        edtCodigoRuta.requestFocus();
    }
}