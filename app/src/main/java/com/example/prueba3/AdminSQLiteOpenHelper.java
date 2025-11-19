package com.example.prueba3;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class AdminSQLiteOpenHelper extends SQLiteOpenHelper {

    private static final String NOMBRE_BD = "administracion.db";
    // Incrementamos la versión para forzar la actualización
    private static final int VERSION_BD = 2;

    // Constantes para los nombres, para no cometer errores de tipeo
    public static final String NOMBRE_TABLA = "estudiantes";
    public static final String COLUMNA_CODIGO = "CODIGO";
    public static final String COLUMNA_NOMBRE = "NOMBRE";
    public static final String COLUMNA_DESCRIPCION = "DESCRIPCION";

    // Sentencia SQL para crear la tabla con TODAS las columnas
    private static final String CREAR_TABLA_ESTUDIANTES =
            "CREATE TABLE " + NOMBRE_TABLA + " (" +
                    COLUMNA_CODIGO + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    COLUMNA_NOMBRE + " TEXT NOT NULL, " +
                    COLUMNA_DESCRIPCION + " TEXT NOT NULL)";

    public AdminSQLiteOpenHelper(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Se ejecuta solo si la base de datos no existe
        db.execSQL(CREAR_TABLA_ESTUDIANTES);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Se ejecuta si VERSION_BD aumenta. Borra la tabla vieja y crea la nueva.
        db.execSQL("DROP TABLE IF EXISTS " + NOMBRE_TABLA);
        onCreate(db);
    }
}