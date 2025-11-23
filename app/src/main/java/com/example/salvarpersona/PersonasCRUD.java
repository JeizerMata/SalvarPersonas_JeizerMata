package com.example.salvarpersona;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import java.util.ArrayList;

public class PersonasCRUD {

    private final PersonasDBHelper dbHelper;

    public PersonasCRUD(Context context) {
        dbHelper = new PersonasDBHelper(context);
    }

    // INSERTAR
    public void insertar(Persona persona) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(PersonasDBHelper.COL_NOMBRES, persona.getNombres());
        values.put(PersonasDBHelper.COL_APELLIDOS, persona.getApellidos());
        values.put(PersonasDBHelper.COL_EDAD, persona.getEdad());
        values.put(PersonasDBHelper.COL_CORREO, persona.getCorreo());
        values.put(PersonasDBHelper.COL_DIRECCION, persona.getDireccion());

        db.insert(PersonasDBHelper.TABLE_NAME, null, values);
        db.close();
    }

    // ACTUALIZAR (por correo)
    public void actualizar(Persona persona) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(PersonasDBHelper.COL_NOMBRES, persona.getNombres());
        values.put(PersonasDBHelper.COL_APELLIDOS, persona.getApellidos());
        values.put(PersonasDBHelper.COL_EDAD, persona.getEdad());
        values.put(PersonasDBHelper.COL_DIRECCION, persona.getDireccion());

        db.update(PersonasDBHelper.TABLE_NAME, values,
                PersonasDBHelper.COL_CORREO + "=?",
                new String[]{persona.getCorreo()});
        db.close();
    }

    // ELIMINAR (por correo)
    public void eliminar(String correo) {
        SQLiteDatabase db = dbHelper.getWritableDatabase();
        db.delete(PersonasDBHelper.TABLE_NAME,
                PersonasDBHelper.COL_CORREO + "=?",
                new String[]{correo});
        db.close();
    }

    // SELECCIONAR TODOS
    public ArrayList<Persona> obtenerTodas() {
        ArrayList<Persona> lista = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + PersonasDBHelper.TABLE_NAME, null);

        if (cursor.moveToFirst()) {
            do {
                String nombres = cursor.getString(cursor.getColumnIndexOrThrow(PersonasDBHelper.COL_NOMBRES));
                String apellidos = cursor.getString(cursor.getColumnIndexOrThrow(PersonasDBHelper.COL_APELLIDOS));
                int    edad      = cursor.getInt(cursor.getColumnIndexOrThrow(PersonasDBHelper.COL_EDAD));
                String correo    = cursor.getString(cursor.getColumnIndexOrThrow(PersonasDBHelper.COL_CORREO));
                String direccion = cursor.getString(cursor.getColumnIndexOrThrow(PersonasDBHelper.COL_DIRECCION));

                Persona p = new Persona(nombres, apellidos, edad, correo, direccion);
                lista.add(p);
            } while (cursor.moveToNext());
        }

        cursor.close();
        db.close();

        return lista;
    }
}
