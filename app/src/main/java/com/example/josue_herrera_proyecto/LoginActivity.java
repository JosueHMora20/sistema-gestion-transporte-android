package com.example.josue_herrera_proyecto;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.josue_herrera_proyecto.basedatos.LoginSQLiteHelper;
import com.example.josue_herrera_proyecto.utilidades.SeguridadUtils;

public class LoginActivity extends AppCompatActivity {

    private EditText edtUsuario;
    private EditText edtContrasena;
    private Button btnIniciarSesion;

    private LoginSQLiteHelper loginSQLiteHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

        edtUsuario = findViewById(R.id.edtUsuario);
        edtContrasena = findViewById(R.id.edtContrasena);
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);

        loginSQLiteHelper = new LoginSQLiteHelper(this);

        // Sin usuario por defecto: la primera vez se crea uno.
        if (!loginSQLiteHelper.hayUsuarios()) {
            mostrarDialogoCrearUsuario();
        }

        btnIniciarSesion.setOnClickListener(v -> {

            String usuario =
                    edtUsuario.getText().toString().trim();

            // La contraseña no se recorta: se usa exactamente como se escribió.
            String contrasena =
                    edtContrasena.getText().toString();

            if (usuario.isEmpty() || contrasena.isEmpty()) {

                Toast.makeText(
                        LoginActivity.this,
                        "Complete todos los campos",
                        Toast.LENGTH_SHORT
                ).show();

            } else {

                boolean usuarioValido =
                        loginSQLiteHelper.validarUsuario(
                                usuario,
                                contrasena
                        );

                if (usuarioValido) {

                    Toast.makeText(
                            LoginActivity.this,
                            "Bienvenido",
                            Toast.LENGTH_SHORT
                    ).show();

                    Intent intent =
                            new Intent(
                                    LoginActivity.this,
                                    MainActivity.class
                            );

                    startActivity(intent);

                    finish();

                } else {

                    Toast.makeText(
                            LoginActivity.this,
                            "Usuario o contraseña incorrectos",
                            Toast.LENGTH_SHORT
                    ).show();
                }
            }
        });
    }

    /**
     * Pide crear el primer usuario cuando la base de datos está vacía.
     * La contraseña se guarda solo como hash con sal.
     */
    private void mostrarDialogoCrearUsuario() {

        LinearLayout contenedor = new LinearLayout(this);
        contenedor.setOrientation(LinearLayout.VERTICAL);

        int margen = (int) (20 * getResources().getDisplayMetrics().density);
        contenedor.setPadding(margen, margen / 2, margen, 0);

        EditText edtNuevoUsuario = new EditText(this);
        edtNuevoUsuario.setHint(
                "Usuario (mínimo "
                        + SeguridadUtils.LONGITUD_MINIMA_USUARIO
                        + " caracteres)");
        edtNuevoUsuario.setInputType(InputType.TYPE_CLASS_TEXT);

        EditText edtNuevaContrasena = new EditText(this);
        edtNuevaContrasena.setHint(
                "Contraseña (mínimo "
                        + SeguridadUtils.LONGITUD_MINIMA_CONTRASENA
                        + " caracteres)");
        edtNuevaContrasena.setInputType(
                InputType.TYPE_CLASS_TEXT
                        | InputType.TYPE_TEXT_VARIATION_PASSWORD);

        contenedor.addView(edtNuevoUsuario);
        contenedor.addView(edtNuevaContrasena);

        AlertDialog dialogo = new AlertDialog.Builder(this)
                .setTitle("Crear el primer usuario")
                .setMessage("No hay usuarios registrados. Cree uno para ingresar.")
                .setView(contenedor)
                .setCancelable(false)
                .setPositiveButton("Crear", null)
                .create();

        // Se asigna el clic después de mostrar el diálogo para que no se
        // cierre si los datos no son válidos.
        dialogo.setOnShowListener(d ->
                dialogo.getButton(AlertDialog.BUTTON_POSITIVE)
                        .setOnClickListener(v -> {

                            String nuevoUsuario =
                                    edtNuevoUsuario.getText().toString().trim();

                            String nuevaContrasena =
                                    edtNuevaContrasena.getText().toString();

                            if (!SeguridadUtils.esUsuarioValido(nuevoUsuario)) {

                                Toast.makeText(
                                        LoginActivity.this,
                                        "El usuario debe tener al menos "
                                                + SeguridadUtils.LONGITUD_MINIMA_USUARIO
                                                + " caracteres",
                                        Toast.LENGTH_SHORT
                                ).show();

                            } else if (!SeguridadUtils.esContrasenaValida(nuevaContrasena)) {

                                Toast.makeText(
                                        LoginActivity.this,
                                        "La contraseña debe tener al menos "
                                                + SeguridadUtils.LONGITUD_MINIMA_CONTRASENA
                                                + " caracteres",
                                        Toast.LENGTH_SHORT
                                ).show();

                            } else if (loginSQLiteHelper.registrarUsuario(
                                    nuevoUsuario,
                                    nuevaContrasena)) {

                                Toast.makeText(
                                        LoginActivity.this,
                                        "Usuario creado. Ya puede iniciar sesión",
                                        Toast.LENGTH_SHORT
                                ).show();

                                dialogo.dismiss();

                            } else {

                                Toast.makeText(
                                        LoginActivity.this,
                                        "Ese usuario ya existe",
                                        Toast.LENGTH_SHORT
                                ).show();
                            }
                        }));

        dialogo.show();
    }
}
