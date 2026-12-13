package com.example.josue_herrera_proyecto;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;

import com.example.josue_herrera_proyecto.datos.ArchivoPasajeros;
import com.example.josue_herrera_proyecto.excepciones.PasajeroDuplicadoException;
import com.example.josue_herrera_proyecto.gestores.GestorPasajeros;
import com.example.josue_herrera_proyecto.modelo.Pasajero;
import com.example.josue_herrera_proyecto.modelo.PasajeroEventual;
import com.example.josue_herrera_proyecto.modelo.PasajeroFrecuente;

import java.util.List;

public class PasajerosActivity extends AppCompatActivity {

    private EditText edtCedulaPasajero;
    private EditText edtNombrePasajero;
    private EditText edtTelefonoPasajero;

    private RadioGroup rgTipoPasajero;
    private RadioButton rbFrecuente;
    private RadioButton rbEventual;

    private ImageButton btnVolverPasajeros;
    private Button btnGuardarPasajero;

    private TextView txtListaPasajeros;

    private GestorPasajeros gestorPasajeros;
    private ArchivoPasajeros archivoPasajeros;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_pasajeros);

        conectarComponentes();

        gestorPasajeros = new GestorPasajeros();
        archivoPasajeros = new ArchivoPasajeros(this);

        cargarPasajeros();

        btnGuardarPasajero.setOnClickListener(
                v -> guardarPasajero()
        );

        btnVolverPasajeros.setOnClickListener(
                v -> finish()
        );
    }

    private void conectarComponentes() {

        edtCedulaPasajero =
                findViewById(R.id.edtCedulaPasajero);

        edtNombrePasajero =
                findViewById(R.id.edtNombrePasajero);

        edtTelefonoPasajero =
                findViewById(R.id.edtTelefonoPasajero);

        btnVolverPasajeros =
                findViewById(R.id.btnVolverPasajeros);

        rgTipoPasajero =
                findViewById(R.id.rgTipoPasajero);

        rbFrecuente =
                findViewById(R.id.rbFrecuente);

        rbEventual =
                findViewById(R.id.rbEventual);

        btnGuardarPasajero =
                findViewById(R.id.btnGuardarPasajero);

        txtListaPasajeros =
                findViewById(R.id.txtListaPasajeros);
    }

    private void guardarPasajero() {

        String cedula =
                edtCedulaPasajero.getText().toString().trim();

        String nombre =
                edtNombrePasajero.getText().toString().trim();

        String telefono =
                edtTelefonoPasajero.getText().toString().trim();

        if (cedula.isEmpty()
                || nombre.isEmpty()
                || telefono.isEmpty()) {

            Toast.makeText(
                    this,
                    "Complete todos los campos",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        if (rgTipoPasajero.getCheckedRadioButtonId() == -1) {

            Toast.makeText(
                    this,
                    "Seleccione el tipo de pasajero",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        try {

            Pasajero pasajero;

            if (rbFrecuente.isChecked()) {

                pasajero = new PasajeroFrecuente(
                        cedula,
                        nombre,
                        telefono
                );

            } else {

                pasajero = new PasajeroEventual(
                        cedula,
                        nombre,
                        telefono
                );
            }

            gestorPasajeros.registrarPasajero(pasajero);

            archivoPasajeros.guardarPasajeros(
                    gestorPasajeros
            );

            Toast.makeText(
                    this,
                    "Pasajero registrado correctamente",
                    Toast.LENGTH_SHORT
            ).show();

            limpiarCampos();

            mostrarPasajeros();

        } catch (PasajeroDuplicadoException e) {

            Toast.makeText(
                    this,
                    e.getMessage(),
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
                    "Error al guardar los datos",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void cargarPasajeros() {

        try {

            archivoPasajeros.cargarPasajeros(
                    gestorPasajeros
            );

            mostrarPasajeros();

        } catch (Exception e) {

            Toast.makeText(
                    this,
                    "Error al cargar los pasajeros",
                    Toast.LENGTH_LONG
            ).show();
        }
    }

    private void mostrarPasajeros() {

        List<Pasajero> pasajeros =
                gestorPasajeros.listarPasajeros();

        if (pasajeros.isEmpty()) {

            txtListaPasajeros.setText(
                    "Todavía no hay pasajeros registrados."
            );

            return;
        }

        StringBuilder texto = new StringBuilder();

        int numero = 1;

        for (Pasajero pasajero : pasajeros) {

            texto.append(numero)
                    .append(". ")
                    .append(pasajero.getNombre())
                    .append("\n");

            texto.append("Cédula: ")
                    .append(pasajero.getCedula())
                    .append("\n");

            texto.append("Teléfono: ")
                    .append(pasajero.getTelefono())
                    .append("\n");

            texto.append("Tipo: ")
                    .append(pasajero.getTipoPasajero())
                    .append("\n");

            texto.append("Descuento: ")
                    .append(pasajero.getDescuento())
                    .append("%")
                    .append("\n\n");

            numero++;
        }

        txtListaPasajeros.setText(texto.toString());
    }

    private void limpiarCampos() {

        edtCedulaPasajero.setText("");
        edtNombrePasajero.setText("");
        edtTelefonoPasajero.setText("");

        rgTipoPasajero.clearCheck();

        edtCedulaPasajero.requestFocus();
    }
}