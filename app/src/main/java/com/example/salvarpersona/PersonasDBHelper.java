package com.example.salvarpersona;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class PersonasDBHelper extends SQLiteOpenHelper {

    public static final String DATABASE_NAME = "personas.db";
    public static final int DATABASE_VERSION = 1;

    public static final String TABLE_NAME = "personas";
    public static final String COL_NOMBRES = "nombres";
    public static final String COL_APELLIDOS = "apellidos";
    public static final String COL_EDAD = "edad";
    public static final String COL_CORREO = "correo";
    public static final String COL_DIRECCION = "direccion";

    public PersonasDBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Crear tabla
        String createTable = "CREATE TABLE " + TABLE_NAME + " (" +
                COL_NOMBRES + " TEXT, " +
                COL_APELLIDOS + " TEXT, " +
                COL_EDAD + " INTEGER, " +
                COL_CORREO + " TEXT PRIMARY KEY, " +  // usamos correo como identificador
                COL_DIRECCION + " TEXT)";
        db.execSQL(createTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Si se actualiza la BD se borra y se vuelve a crear
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_NAME);
        onCreate(db);
    }
}
