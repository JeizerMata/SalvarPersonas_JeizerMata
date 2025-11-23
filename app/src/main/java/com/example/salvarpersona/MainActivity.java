package com.example.salvarpersona;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText txtNombres, txtApellidos, txtEdad, txtCorreo, txtDireccion;
    private Button btnSalvar;
    private PersonasCRUD crud;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Referencias a las vistas
        txtNombres = findViewById(R.id.txtNombres);
        txtApellidos = findViewById(R.id.txtApellidos);
        txtEdad = findViewById(R.id.txtEdad);
        txtCorreo = findViewById(R.id.txtCorreo);
        txtDireccion = findViewById(R.id.txtDireccion);
        btnSalvar = findViewById(R.id.btnSalvar);

        crud = new PersonasCRUD(this);

        btnSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                guardarPersona();
            }
        });
    }

    private void guardarPersona() {
        // Validación muy simple
        if (txtNombres.getText().toString().isEmpty() ||
                txtApellidos.getText().toString().isEmpty() ||
                txtEdad.getText().toString().isEmpty() ||
                txtCorreo.getText().toString().isEmpty()) {

            Toast.makeText(this, "Completa los campos obligatorios", Toast.LENGTH_SHORT).show();
            return;
        }

        int edad;
        try {
            edad = Integer.parseInt(txtEdad.getText().toString());
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Edad inválida", Toast.LENGTH_SHORT).show();
            return;
        }

        Persona persona = new Persona(
                txtNombres.getText().toString(),
                txtApellidos.getText().toString(),
                edad,
                txtCorreo.getText().toString(),
                txtDireccion.getText().toString()
        );

        crud.insertar(persona);

        Toast.makeText(this, "Persona guardada", Toast.LENGTH_SHORT).show();

        // Limpiar campos
        txtNombres.setText("");
        txtApellidos.setText("");
        txtEdad.setText("");
        txtCorreo.setText("");
        txtDireccion.setText("");
    }
}
