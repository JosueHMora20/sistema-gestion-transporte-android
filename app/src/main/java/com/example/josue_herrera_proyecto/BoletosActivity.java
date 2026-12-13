package com.example.josue_herrera_proyecto;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;

import com.example.josue_herrera_proyecto.datos.ArchivoBoletos;
import com.example.josue_herrera_proyecto.datos.ArchivoPasajeros;
import com.example.josue_herrera_proyecto.datos.ArchivoRutas;
import com.example.josue_herrera_proyecto.excepciones.BoletoDuplicadoException;
import com.example.josue_herrera_proyecto.excepciones.CapacidadExcedidaException;
import com.example.josue_herrera_proyecto.excepciones.PasajeroNoRegistradoException;
import com.example.josue_herrera_proyecto.excepciones.RutaNoEncontradaException;
import com.example.josue_herrera_proyecto.excepciones.RutaSinBusException;
import com.example.josue_herrera_proyecto.gestores.GestorBoletos;
import com.example.josue_herrera_proyecto.gestores.GestorPasajeros;
import com.example.josue_herrera_proyecto.gestores.GestorRutas;
import com.example.josue_herrera_proyecto.modelo.Boleto;
import com.example.josue_herrera_proyecto.modelo.Bus;
import com.example.josue_herrera_proyecto.modelo.Pasajero;
import com.example.josue_herrera_proyecto.modelo.Ruta;

import java.util.List;

public class BoletosActivity extends AppCompatActivity {

    private EditText edtNumeroBoleto;

    private Spinner spinnerPasajeros;
    private Spinner spinnerRutas;

    private ImageButton btnVolverBoletos;

    private TextView txtDetalleVenta;
    private TextView txtListaBoletos;

    private Button btnVenderBoleto;

    private GestorPasajeros gestorPasajeros;
    private GestorRutas gestorRutas;
    private GestorBoletos gestorBoletos;

    private ArchivoPasajeros archivoPasajeros;
    private ArchivoRutas archivoRutas;
    private ArchivoBoletos archivoBoletos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_boletos);

        conectarComponentes();

        prepararGestores();

        cargarDatos();

        cargarSpinners();

        mostrarBoletos();

        configurarSpinners();

        btnVenderBoleto.setOnClickListener(
                v -> venderBoleto()
        );

        btnVolverBoletos.setOnClickListener(
                v -> finish()
        );

    }

    private void conectarComponentes() {

        edtNumeroBoleto =
                findViewById(R.id.edtNumeroBoleto);

        spinnerPasajeros =
                findViewById(R.id.spinnerPasajeros);

        spinnerRutas =
                findViewById(R.id.spinnerRutas);

        txtDetalleVenta =
                findViewById(R.id.txtDetalleVenta);

        btnVenderBoleto =
                findViewById(R.id.btnVenderBoleto);

        btnVolverBoletos =
                findViewById(R.id.btnVolverBoletos);

        txtListaBoletos =
                findViewById(R.id.txtListaBoletos);
    }

    private void prepararGestores() {

        gestorPasajeros = new GestorPasajeros();
        gestorRutas = new GestorRutas();

        gestorBoletos = new GestorBoletos(
                gestorPasajeros,
                gestorRutas
        );

        archivoPasajeros =
                new ArchivoPasajeros(this);

        archivoRutas =
                new ArchivoRutas(this);

        archivoBoletos =
                new ArchivoBoletos(this);
    }

    private void cargarDatos() {

        try {

            archivoPasajeros.cargarPasajeros(
                    gestorPasajeros
            );

            archivoRutas.cargarRutas(
                    gestorRutas
            );

            archivoBoletos.cargarBoletos(
                    gestorBoletos,
                    gestorPasajeros,
                    gestorRutas
            );

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Error al cargar los datos",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void cargarSpinners() {

        List<Pasajero> pasajeros =
                gestorPasajeros.listarPasajeros();

        ArrayAdapter<Pasajero> adapterPasajeros =
                new ArrayAdapter<>(
                        this,
                        R.layout.spinner_item,
                        pasajeros
                );

        adapterPasajeros.setDropDownViewResource(
                R.layout.spinner_dropdown_item
        );

        spinnerPasajeros.setAdapter(
                adapterPasajeros
        );


        List<Ruta> rutas =
                gestorRutas.listarRutas();

        ArrayAdapter<Ruta> adapterRutas =
                new ArrayAdapter<>(
                        this,
                        R.layout.spinner_item,
                        rutas
                );

        adapterRutas.setDropDownViewResource(
                R.layout.spinner_dropdown_item
        );

        spinnerRutas.setAdapter(
                adapterRutas
        );
    }

    private void configurarSpinners() {

        AdapterView.OnItemSelectedListener listener =
                new AdapterView.OnItemSelectedListener() {

                    @Override
                    public void onItemSelected(
                            AdapterView<?> parent,
                            View view,
                            int position,
                            long id) {

                        actualizarDetalleVenta();
                    }

                    @Override
                    public void onNothingSelected(
                            AdapterView<?> parent) {

                        txtDetalleVenta.setText(
                                "Seleccione un pasajero y una ruta."
                        );
                    }
                };

        spinnerPasajeros.setOnItemSelectedListener(
                listener
        );

        spinnerRutas.setOnItemSelectedListener(
                listener
        );

        actualizarDetalleVenta();
    }

    private void actualizarDetalleVenta() {

        Pasajero pasajero =
                (Pasajero) spinnerPasajeros
                        .getSelectedItem();

        Ruta ruta =
                (Ruta) spinnerRutas
                        .getSelectedItem();

        if (pasajero == null || ruta == null) {

            txtDetalleVenta.setText(
                    "Debe existir al menos un pasajero y una ruta."
            );

            return;
        }

        double precioBase =
                ruta.getPrecioBase();

        double descuento =
                pasajero.getDescuento();

        double precioFinal =
                precioBase
                        - (precioBase * descuento / 100.0);

        StringBuilder detalle =
                new StringBuilder();

        detalle.append("Precio base: $")
                .append(String.format("%.2f", precioBase))
                .append("\n");

        detalle.append("Descuento: ")
                .append(descuento)
                .append("%")
                .append("\n");

        detalle.append("Precio final: $")
                .append(String.format("%.2f", precioFinal))
                .append("\n");

        if (ruta.tieneBusAsignado()) {

            Bus bus = ruta.getBusAsignado();

            detalle.append("Bus: ")
                    .append(bus.getPlaca())
                    .append("\n");

            detalle.append("Asientos disponibles: ")
                    .append(
                            bus.obtenerAsientosDisponibles()
                    );
        }

        txtDetalleVenta.setText(
                detalle.toString()
        );
    }

    private void venderBoleto() {

        String numeroBoleto =
                edtNumeroBoleto.getText()
                        .toString()
                        .trim();

        if (numeroBoleto.isEmpty()) {

            Toast.makeText(
                    this,
                    "Ingrese el número del boleto",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        Pasajero pasajero =
                (Pasajero) spinnerPasajeros
                        .getSelectedItem();

        Ruta ruta =
                (Ruta) spinnerRutas
                        .getSelectedItem();

        if (pasajero == null) {

            Toast.makeText(
                    this,
                    "No existen pasajeros registrados",
                    Toast.LENGTH_LONG
            ).show();

            return;
        }

        if (ruta == null) {

            Toast.makeText(
                    this,
                    "No existen rutas registradas",
                    Toast.LENGTH_LONG
            ).show();

            return;
        }

        try {

            Boleto boleto =
                    gestorBoletos.venderBoleto(
                            numeroBoleto,
                            pasajero.getCedula(),
                            ruta.getCodigo()
                    );

            archivoBoletos.guardarBoletos(
                    gestorBoletos
            );

            archivoRutas.guardarRutas(
                    gestorRutas
            );

            Toast.makeText(
                    this,
                    "Boleto vendido. Total: $"
                            + String.format(
                            "%.2f",
                            boleto.calcularPrecioFinal()
                    ),
                    Toast.LENGTH_LONG
            ).show();

            edtNumeroBoleto.setText("");

            mostrarBoletos();

            actualizarDetalleVenta();

        } catch (BoletoDuplicadoException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (PasajeroNoRegistradoException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (RutaNoEncontradaException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (RutaSinBusException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (CapacidadExcedidaException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
                    Toast.LENGTH_LONG
            ).show();

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Error al guardar la venta",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void mostrarBoletos() {

        List<Boleto> boletos =
                gestorBoletos.listarBoletos();

        if (boletos.isEmpty()) {

            txtListaBoletos.setText(
                    "Todavía no hay boletos vendidos."
            );

            return;
        }

        StringBuilder texto =
                new StringBuilder();

        int numero = 1;

        for (Boleto boleto : boletos) {

            texto.append(numero)
                    .append(". Boleto: ")
                    .append(
                            boleto.getNumeroBoleto()
                    )
                    .append("\n");

            texto.append("Pasajero: ")
                    .append(
                            boleto.getPasajero().getNombre()
                    )
                    .append("\n");

            texto.append("Ruta: ")
                    .append(
                            boleto.getRuta().getCodigo()
                    )
                    .append(" - ")
                    .append(
                            boleto.getRuta().getOrigen()
                    )
                    .append(" -> ")
                    .append(
                            boleto.getRuta().getDestino()
                    )
                    .append("\n");

            texto.append("Descuento: ")
                    .append(
                            boleto.obtenerPorcentajeDescuento()
                    )
                    .append("%")
                    .append("\n");

            texto.append("Total: $")
                    .append(
                            String.format(
                                    "%.2f",
                                    boleto.calcularPrecioFinal()
                            )
                    )
                    .append("\n");

            texto.append("Fecha: ")
                    .append(
                            boleto.getFechaCompra()
                    )
                    .append("\n\n");

            numero++;
        }

        txtListaBoletos.setText(
                texto.toString()
        );
    }
}