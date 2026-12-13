package com.example.josue_herrera_proyecto.utilidades;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

/**
 * Utilidades para guardar contraseñas de forma segura.
 *
 * Nunca se guarda la contraseña: se guarda un hash PBKDF2-HMAC-SHA256
 * calculado con una sal aleatoria distinta para cada usuario.
 */
public final class SeguridadUtils {

    private static final String ALGORITMO = "PBKDF2WithHmacSHA256";
    private static final int ITERACIONES = 120_000;
    private static final int LONGITUD_CLAVE_BITS = 256;
    private static final int LONGITUD_SAL_BYTES = 16;

    public static final int LONGITUD_MINIMA_USUARIO = 4;
    public static final int LONGITUD_MINIMA_CONTRASENA = 8;

    private SeguridadUtils() {
    }

    /** Genera una sal aleatoria y la devuelve en Base64. */
    public static String generarSal() {
        byte[] sal = new byte[LONGITUD_SAL_BYTES];
        new SecureRandom().nextBytes(sal);
        return Base64.getEncoder().encodeToString(sal);
    }

    /** Calcula el hash de la contraseña con la sal indicada (Base64). */
    public static String calcularHash(String contrasena, String salBase64) {
        PBEKeySpec especificacion = new PBEKeySpec(
                contrasena.toCharArray(),
                Base64.getDecoder().decode(salBase64),
                ITERACIONES,
                LONGITUD_CLAVE_BITS
        );

        try {
            byte[] hash = SecretKeyFactory
                    .getInstance(ALGORITMO)
                    .generateSecret(especificacion)
                    .getEncoded();

            return Base64.getEncoder().encodeToString(hash);

        } catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
            throw new IllegalStateException(
                    "No se pudo calcular el hash de la contraseña.", e);
        } finally {
            especificacion.clearPassword();
        }
    }

    /** Compara la contraseña ingresada con el hash guardado, en tiempo constante. */
    public static boolean coincide(
            String contrasena,
            String salBase64,
            String hashGuardado) {

        byte[] calculado = calcularHash(contrasena, salBase64)
                .getBytes(StandardCharsets.UTF_8);

        byte[] guardado = hashGuardado
                .getBytes(StandardCharsets.UTF_8);

        return MessageDigest.isEqual(calculado, guardado);
    }

    public static boolean esUsuarioValido(String usuario) {
        return usuario != null
                && usuario.trim().length() >= LONGITUD_MINIMA_USUARIO;
    }

    public static boolean esContrasenaValida(String contrasena) {
        return contrasena != null
                && contrasena.length() >= LONGITUD_MINIMA_CONTRASENA;
    }
}
