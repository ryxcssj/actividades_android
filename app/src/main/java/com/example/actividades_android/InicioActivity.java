package com.example.actividades_android;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

public class InicioActivity extends InicioActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_inicio);

        EditText ETNombreFoto = findViewById(R.id.ETNombreFoto);
        Button BTAceptar = findViewById(R.id.BTAceptar);

        BTAceptar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = ETNombreFoto.getText().toString();

                // Enviar el nombre a la segunda Activity
                Intent intent = new Intent(InicioActivity.this, AResultado.class);
                intent.putExtra("STNombre", nombre);
                startActivity(intent);
            }
        });
    }
}
