package com.example.josue_herrera_proyecto.basedatos;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.josue_herrera_proyecto.utilidades.SeguridadUtils;

public class LoginSQLiteHelper extends SQLiteOpenHelper {

    private static final String NOMBRE_BD = "login.db";

    // Versión 2: las contraseñas se guardan con hash y sal (la versión 1
    // las guardaba en texto plano y traía un usuario por defecto).
    private static final int VERSION_BD = 2;

    private static final String TABLA_USUARIOS = "usuarios";

    public LoginSQLiteHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        // No se crea ningún usuario por defecto: el primer usuario
        // lo registra quien instala la aplicación.
        String crearTabla =
                "CREATE TABLE " + TABLA_USUARIOS + " (" +
                        "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                        "usuario TEXT NOT NULL UNIQUE, " +
                        "hash TEXT NOT NULL, " +
                        "sal TEXT NOT NULL" +
                        ")";

        db.execSQL(crearTabla);
    }

    @Override
    public void onUpgrade(
            SQLiteDatabase db,
            int oldVersion,
            int newVersion) {

        db.execSQL(
                "DROP TABLE IF EXISTS " + TABLA_USUARIOS
        );

        onCreate(db);
    }

    /** Indica si ya existe al menos un usuario registrado. */
    public boolean hayUsuarios() {

        SQLiteDatabase db = getReadableDatabase();

        return DatabaseUtils.queryNumEntries(db, TABLA_USUARIOS) > 0;
    }

    /**
     * Registra un usuario nuevo guardando solo el hash de su contraseña.
     *
     * @return true si se registró; false si el usuario ya existe.
     */
    public boolean registrarUsuario(
            String usuario,
            String contrasena) {

        if (existeUsuario(usuario)) {
            return false;
        }

        String sal = SeguridadUtils.generarSal();
        String hash = SeguridadUtils.calcularHash(contrasena, sal);

        ContentValues valores = new ContentValues();

        valores.put("usuario", usuario);
        valores.put("hash", hash);
        valores.put("sal", sal);

        SQLiteDatabase db = getWritableDatabase();

        return db.insert(TABLA_USUARIOS, null, valores) != -1;
    }

    private boolean existeUsuario(String usuario) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.query(
                TABLA_USUARIOS,
                new String[]{"id"},
                "usuario = ?",
                new String[]{usuario},
                null,
                null,
                null
        );

        try {
            return cursor.moveToFirst();
        } finally {
            cursor.close();
        }
    }

    /**
     * Valida las credenciales. La consulta es parametrizada (no se
     * concatena texto del usuario en el SQL) y la contraseña se compara
     * contra el hash guardado.
     */
    public boolean validarUsuario(
            String usuario,
            String contrasena) {

        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.query(
                TABLA_USUARIOS,
                new String[]{"hash", "sal"},
                "usuario = ?",
                new String[]{usuario},
                null,
                null,
                null
        );

        try {
            if (!cursor.moveToFirst()) {
                return false;
            }

            String hashGuardado = cursor.getString(0);
            String sal = cursor.getString(1);

            return SeguridadUtils.coincide(
                    contrasena,
                    sal,
                    hashGuardado
            );

        } finally {
            cursor.close();
        }
    }
}
