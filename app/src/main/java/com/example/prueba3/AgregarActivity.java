package com.example.prueba3; // O tu paquete

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class AgregarActivity extends AppCompatActivity {

    private EditText etNombre, etDescripcion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar);

        etNombre = findViewById(R.id.etNombre);
        etDescripcion = findViewById(R.id.etDescripcion);
        Button btnGuardar = findViewById(R.id.btnGuardar);

        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                guardarEstudiante();
            }
        });
    }

    // En AgregarActivity.java, reemplaza el método completo

    private void guardarEstudiante() {
        // 1. Abrir la base de datos en modo escritura
        AdminSQLiteOpenHelper admin = new AdminSQLiteOpenHelper(this);
        SQLiteDatabase bd = admin.getWritableDatabase();

        // 2. Obtener los textos de los EditText
        String nombre = etNombre.getText().toString();
        String descripcion = etDescripcion.getText().toString();

        // 3. Validar que los campos no estén vacíos
        if (!nombre.isEmpty() && !descripcion.isEmpty()) {

            // 4. Preparar los datos para la inserción
            ContentValues registro = new ContentValues();

            // --- ¡ESTA ES LA CORRECCIÓN IMPORTANTE! ---
            // Usamos las constantes de AdminSQLiteOpenHelper para evitar errores.
            registro.put(AdminSQLiteOpenHelper.COLUMNA_NOMBRE, nombre);
            registro.put(AdminSQLiteOpenHelper.COLUMNA_DESCRIPCION, descripcion);
            // --- FIN DE LA CORRECCIÓN ---

            // 5. Insertar en la base de datos Y OBTENER EL RESULTADO
            long id = bd.insert(AdminSQLiteOpenHelper.NOMBRE_TABLA, null, registro);

            // 6. Cerrar la base de datos
            bd.close();

            // 7. MOSTRAR UN MENSAJE DEPENDIENDO DEL RESULTADO DE LA INSERCIÓN
            if (id > 0) {
                // Si id es mayor que 0, la inserción fue exitosa
                Toast.makeText(this, "¡Guardado con ÉXITO! ID: " + id, Toast.LENGTH_LONG).show();
            } else {
                // Si id es -1, hubo un error
                Toast.makeText(this, "ERROR: No se pudo guardar el registro", Toast.LENGTH_LONG).show();
            }

            // 8. Cerrar la actividad y volver a la lista
            finish();

        } else {
            Toast.makeText(this, "Debes llenar todos los campos", Toast.LENGTH_SHORT).show();
        }
    }
}