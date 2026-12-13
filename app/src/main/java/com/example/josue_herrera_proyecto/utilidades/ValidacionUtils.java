package com.example.josue_herrera_proyecto.utilidades;

public final class ValidacionUtils {

    public static final String PATRON_CEDULA = "\\d{10}";

    public static final String PATRON_TELEFONO = "\\d{10}";

    public static final String PATRON_NOMBRE =
            "[\\p{L} .'\\-]{2,}";

    private ValidacionUtils() {
        // Evita crear objetos de esta clase.
    }

    public static boolean esCedula(String valor) {
        return valor != null
                && valor.trim().matches(PATRON_CEDULA);
    }

    public static boolean esNombre(String valor) {
        return valor != null
                && valor.trim().matches(PATRON_NOMBRE);
    }

    public static boolean esTelefono(String valor) {
        return valor != null
                && valor.trim().matches(PATRON_TELEFONO);
    }
}