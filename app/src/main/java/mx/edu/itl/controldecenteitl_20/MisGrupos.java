package mx.edu.itl.controldecenteitl_20;

import android.content.Intent;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class MisGrupos extends AppCompatActivity {
    private static final int EDITAR_ACTIVIDAD_REQUEST_CODE = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.subject_menu);

        // Actualizar el ListView al crear la actividad
        actualizarListView();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == EDITAR_ACTIVIDAD_REQUEST_CODE && resultCode == RESULT_OK) {
            // Actualizar el ListView aquí
            actualizarListView();
        }
    }

    public void btnAccionClick ( View v ) {
        if (v.getId() == R.id.btn_back_subjects_menu) {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        } else if (v.getId() == R.id.btnAddMateria) {
            Intent intent = new Intent(this, AgregarMateria.class);
            startActivity(intent);
        }
    }

    // Método para actualizar el ListView con las materias de la base de datos
    private void actualizarListView() {
        // Obtener la lista de materias desde la base de datos
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String[] projection = {DatabaseHelper.COLUMN_NOM_MATERIA};
        Cursor cursor = db.query(DatabaseHelper.TABLE_MATERIA, projection, null, null, null, null, null);

        // Crear un ArrayAdapter para el ListView
        List<String> materiasList = new ArrayList<>();
        while (cursor.moveToNext()) {
            String nombreMateria = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NOM_MATERIA));
            materiasList.add(nombreMateria);
        }
        cursor.close();

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, materiasList);

        // Configurar el ListView
        ListView listView = findViewById(R.id.lstvMaterias);
        listView.setAdapter(adapter);

        // Cerrar la conexión a la base de datos
        db.close();

        // Configurar el clic simple en el ListView
        listView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                // Obtener el nombre de la materia seleccionada
                String nombreMateria = materiasList.get(position);
                // Redirigir a la actividad MenuActividades
                Intent intent = new Intent(MisGrupos.this, MenuActividades.class);
                // Pasar el nombre de la materia como extra
                intent.putExtra("nombreMateria", nombreMateria);
                startActivity(intent);
            }
        });

        // Configurar el clic largo en el ListView
        listView.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener() {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id) {
                // Obtener el nombre de la materia seleccionada
                String nombreMateria = materiasList.get(position);
                // Manejar el clic largo (aquí debes especificar la actividad o fragmento al que deseas ir)
                Intent intent = new Intent(MisGrupos.this, EditarActividad.class);
                // Puedes pasar datos adicionales si es necesario
                intent.putExtra("nombreMateria", nombreMateria);
                startActivity(intent);

                // Devolver true para indicar que el evento fue manejado
                return true;
            }
        });
    }

    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
        DatabaseHelper dbHelper = new DatabaseHelper(this);
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        String[] projection = {DatabaseHelper.COLUMN_NOM_MATERIA};
        // Crear un ArrayAdapter para el ListView
        List<String> materiasList = new ArrayList<>();
        Cursor cursor = db.query(DatabaseHelper.TABLE_MATERIA, projection, null, null, null, null, null);
        while (cursor.moveToNext()) {
            String nombreMateria = cursor.getString(cursor.getColumnIndexOrThrow(DatabaseHelper.COLUMN_NOM_MATERIA));
            materiasList.add(nombreMateria);
        }
        cursor.close();
        // Obtener el nombre de la materia seleccionada
        String nombreMateria = materiasList.get(position);
        // Redirigir a la actividad MenuActividades
        Intent intent = new Intent(MisGrupos.this, MenuActividades.class);
        // Pasar el nombre de la materia como extra
        intent.putExtra("nombreMateria", nombreMateria);
        // Iniciar EditarActividad con startActivityForResult
        startActivityForResult(intent, EDITAR_ACTIVIDAD_REQUEST_CODE);
    }
}
