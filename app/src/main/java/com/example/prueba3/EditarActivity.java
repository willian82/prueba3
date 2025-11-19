package com.example.prueba3;


import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditarActivity extends AppCompatActivity {

    private EditText etNombre, etDescripcion;
    private int codigoEstudiante;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar);

        etNombre = findViewById(R.id.etNombreEditar);
        etDescripcion = findViewById(R.id.etDescripcionEditar);
        Button btnActualizar = findViewById(R.id.btnActualizar);

        codigoEstudiante = getIntent().getIntExtra("CODIGO", -1);

        if (codigoEstudiante != -1) {
            cargarDatosParaEdicion();
        }

        btnActualizar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                actualizarEstudiante();
            }
        });
    }

    private void cargarDatosParaEdicion() {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this);
        SQLiteDatabase bd = admin.getReadableDatabase();
        Cursor cursor = bd.rawQuery("SELECT NOMBRE, DESCRIPCION FROM " + AdminSQLiteOpenHelper.NOMBRE_TABLA + " WHERE CODIGO = " + codigoEstudiante, null);

        if (cursor.moveToFirst()) {
            etNombre.setText(cursor.getString(0));
            etDescripcion.setText(cursor.getString(1));
        }
        cursor.close();
        bd.close();
    }

    private void actualizarEstudiante() {
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this);
        SQLiteDatabase bd = admin.getWritableDatabase();

        String nombre = etNombre.getText().toString();
        String descripcion = etDescripcion.getText().toString();

        if (!nombre.isEmpty() && !descripcion.isEmpty()) {
            ContentValues registro = new ContentValues();
            registro.put("NOMBRE", nombre);
            registro.put("DESCRIPCION", descripcion);

            int cantidad = bd.update(AdminSQLiteOpenHelper.NOMBRE_TABLA, registro, "CODIGO=" + codigoEstudiante, null);
            bd.close();

            if (cantidad == 1) {
                Toast.makeText(this, "Datos actualizados", Toast.LENGTH_SHORT).show();
                finish(); // Vuelve a la actividad anterior.
            } else {
                Toast.makeText(this, "Error al actualizar", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Debes llenar todos los campos", Toast.LENGTH_SHORT).show();
        }
    }
}
