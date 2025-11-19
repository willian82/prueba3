package com.example.prueba3; // O tu paquete correspondiente

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class ListarActivity extends AppCompatActivity {

    private ListView lvEstudiantes;
    private ArrayList<String> listaNombres;
    private ArrayList<Integer> listaCodigos;

    // ¡ESTE ES EL CAMBIO CLAVE!
    @Override
    protected void onResume() {
        super.onResume();
        cargarLista(); // Llama a cargarLista() cada vez que la actividad se vuelve visible.
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar);

        lvEstudiantes = findViewById(R.id.listViewEstudiantes);
        Button btnIrAgregar = findViewById(R.id.btnIrAgregar);

        // Ya no es necesario llamar a cargarLista() aquí, porque onResume() se ejecuta después de onCreate().

        lvEstudiantes.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                Intent intent = new Intent(ListarActivity.this, VerActivity.class);
                intent.putExtra("CODIGO", listaCodigos.get(position));
                startActivity(intent);
            }
        });

        btnIrAgregar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ListarActivity.this, AgregarActivity.class);
                startActivity(intent);
            }
        });
    }

    private void cargarLista() {
        listaNombres = new ArrayList<>();
        listaCodigos = new ArrayList<>();
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this);
        SQLiteDatabase bd = admin.getReadableDatabase();

        Cursor cursor = bd.rawQuery("SELECT CODIGO, NOMBRE FROM " + AdminSQLiteOpenHelper.NOMBRE_TABLA, null);

        if (cursor.moveToFirst()) {
            do {
                listaCodigos.add(cursor.getInt(0));
                listaNombres.add(cursor.getString(1));
            } while (cursor.moveToNext());
        }
        cursor.close();
        bd.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaNombres);
        lvEstudiantes.setAdapter(adapter);
    }
}