package com.example.prueba3;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Esta línea carga el nuevo diseño con la animación
        setContentView(R.layout.activity_main);

        // Duración de la pantalla de inicio en milisegundos
        int SPLASH_TIME_OUT = 5000; // 5 segundos

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Este código se ejecutará después de 5 segundos
                Intent i = new Intent(MainActivity.this, ListarActivity.class);
                startActivity(i);

                // Cierra esta actividad para que el usuario no pueda volver a ella
                finish();
            }
        }, SPLASH_TIME_OUT);
    }
}
