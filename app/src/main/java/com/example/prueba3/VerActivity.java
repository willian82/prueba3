package com.example.prueba3; // O tu paquete

import android.content.DialogInterface;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class VerActivity extends AppCompatActivity {

    private TextView tvNombre, tvDescripcion;
    private Button btnEditar, btnEliminar;
    private int idNota; // Guardará el ID de la nota que estamos viendo

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver); // Asegúrate de tener este layout

        tvNombre = findViewById(R.id.tvNombre);
        tvDescripcion = findViewById(R.id.tvDescripcion);
        btnEditar = findViewById(R.id.btnEditar);
        btnEliminar = findViewById(R.id.btnEliminar);

        // . Recibir el ID de la nota desde ListarActivity
        if (getIntent().hasExtra("CODIGO")) {
            idNota = getIntent().getIntExtra("CODIGO", -1);
        } else {
            Toast.makeText(this, "Error: No se recibió el ID", Toast.LENGTH_SHORT).show();
            finish();
            return;
        }

        //Cargar los datos de la nota desde la BD
        cargarDatosNota();

        // Configurar el botón de eliminar
        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Mostramos un diálogo de confirmación antes de borrar
                confirmarEliminacion();
            }
        });

        //  Configurar el botón de editar (opcional, si ya lo tienes)
        btnEditar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VerActivity.this, EditarActivity.class);
                intent.putExtra("CODIGO", idNota);
                startActivity(intent);
                // Cerramos VerActivity para que al volver de Editar,
                finish();
            }
        });
    }

    private void cargarDatosNota() {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this);
        SQLiteDatabase bd = admin.getReadableDatabase();
        Cursor cursor = bd.rawQuery("SELECT " + AdminSQLiteOpenHelper.COLUMNA_NOMBRE + ", " + AdminSQLiteOpenHelper.COLUMNA_DESCRIPCION +
                " FROM " + AdminSQLiteOpenHelper.NOMBRE_TABLA + " WHERE " + AdminSQLiteOpenHelper.COLUMNA_CODIGO + " = " + idNota, null);

        if (cursor.moveToFirst()) {
            tvNombre.setText(cursor.getString(0));
            tvDescripcion.setText(cursor.getString(1));
        }
        cursor.close();
        bd.close();
    }

    private void confirmarEliminacion() {
        new AlertDialog.Builder(this)
                .setTitle("Confirmar eliminación")
                .setMessage("¿Estás seguro de que quieres eliminar esta nota?")
                .setPositiveButton("Sí, eliminar", new DialogInterface.OnClickListener() {
                    public void onClick(DialogInterface dialog, int which) {
                        eliminarNota();
                    }
                })
                .setNegativeButton("No", null) // No hace nada si se presiona "No"
                .setIcon(android.R.drawable.ic_dialog_alert)
                .show();
    }

    private void eliminarNota() {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this);
        SQLiteDatabase bd = admin.getWritableDatabase();

        // Usamos el método delete() para borrar la fila
        int cantidad = bd.delete(AdminSQLiteOpenHelper.NOMBRE_TABLA,
                AdminSQLiteOpenHelper.COLUMNA_CODIGO + " = ?", new String[]{String.valueOf(idNota)});

        bd.close();

        if (cantidad > 0) {

            Toast.makeText(this, "Nota eliminada", Toast.LENGTH_SHORT).show();
            finish(); 
        } else {
            Toast.makeText(this, "Error: No se pudo eliminar la nota", Toast.LENGTH_SHORT).show();
        }
    }
}