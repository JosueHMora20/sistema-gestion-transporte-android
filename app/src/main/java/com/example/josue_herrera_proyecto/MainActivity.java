package com.example.josue_herrera_proyecto;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import android.widget.ImageButton;
public class MainActivity extends AppCompatActivity {

    private DrawerLayout drawerLayout;

    private Button btnInicioBottom;

    // Botón que abre el menú
    private ImageButton btnAbrirMenu;

    // Botones principales
    private Button btnPasajeros;
    private Button btnRutas;
    private Button btnBoletos;

    // Botones del menú lateral
    private Button btnMenuInicio;
    private Button btnMenuPasajeros;
    private Button btnMenuRutas;
    private Button btnMenuBoletos;
    private Button btnCerrarSesion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        conectarComponentes();

        configurarBotonesPrincipales();

        configurarMenuLateral();
    }

    private void conectarComponentes() {

        drawerLayout =
                findViewById(R.id.drawerLayout);

        btnAbrirMenu =
                findViewById(R.id.btnAbrirMenu);

        // Botones centrales
        btnPasajeros =
                findViewById(R.id.btnPasajeros);

        btnRutas =
                findViewById(R.id.btnRutas);

        btnBoletos =
                findViewById(R.id.btnBoletos);

        // Botones del Drawer
        btnMenuInicio =
                findViewById(R.id.btnMenuInicio);

        btnMenuPasajeros =
                findViewById(R.id.btnMenuPasajeros);

        btnMenuRutas =
                findViewById(R.id.btnMenuRutas);

        btnMenuBoletos =
                findViewById(R.id.btnMenuBoletos);

        btnCerrarSesion =
                findViewById(R.id.btnCerrarSesion);

        btnInicioBottom = findViewById(R.id.btnInicioBottom);
    }

    private void configurarBotonesPrincipales() {

        btnPasajeros.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            PasajerosActivity.class
                    );

            startActivity(intent);
        });

        btnRutas.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            RutasActivity.class
                    );

            startActivity(intent);
        });

        btnBoletos.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            BoletosActivity.class
                    );

            startActivity(intent);
        });

        btnInicioBottom.setOnClickListener(v -> {
            // Ya estamos en la pantalla de inicio.
        });

    }

    private void configurarMenuLateral() {

        // Abrir Drawer
        btnAbrirMenu.setOnClickListener(v -> {

            drawerLayout.openDrawer(
                    GravityCompat.START
            );
        });

        // Inicio solamente cierra el Drawer
        btnMenuInicio.setOnClickListener(v -> {

            drawerLayout.closeDrawer(
                    GravityCompat.START
            );
        });

        // Pasajeros
        btnMenuPasajeros.setOnClickListener(v -> {

            drawerLayout.closeDrawer(
                    GravityCompat.START
            );

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            PasajerosActivity.class
                    );

            startActivity(intent);
        });

        // Rutas
        btnMenuRutas.setOnClickListener(v -> {

            drawerLayout.closeDrawer(
                    GravityCompat.START
            );

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            RutasActivity.class
                    );

            startActivity(intent);
        });

        // Boletos
        btnMenuBoletos.setOnClickListener(v -> {

            drawerLayout.closeDrawer(
                    GravityCompat.START
            );

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            BoletosActivity.class
                    );

            startActivity(intent);
        });

        // Cerrar sesión
        btnCerrarSesion.setOnClickListener(v -> {

            Intent intent =
                    new Intent(
                            MainActivity.this,
                            LoginActivity.class
                    );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK
                            | Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
        });
    }
}