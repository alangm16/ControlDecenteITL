package mx.edu.itl.controldecenteitl_20;

import android.content.ContentValues;
import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class AgregarMateria extends AppCompatActivity {

    private EditText edtTxtAddMat;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.subject_add);

        edtTxtAddMat = findViewById(R.id.edtTxtAddMat);
        dbHelper = new DatabaseHelper(this);

    }

    public void btnAccionClick ( View v ) {
        if (v.getId() == R.id.btn_back_subjects_menu) {
            Intent intent = new Intent(this, MisGrupos.class);
            startActivity(intent);
        } else if (v.getId() == R.id.btnEditMat) {
            agregarMateria();
        }
    }

    private void agregarMateria() {
        String nombreMateria = edtTxtAddMat.getText().toString().trim();

        if (!nombreMateria.isEmpty()) {
            // Agregar la materia utilizando el método de DatabaseHelper
            boolean materiaAgregada = dbHelper.agregarMateria(nombreMateria);

            if (materiaAgregada) {
                // Materia agregada correctamente
                Toast.makeText(this, "Materia agregada correctamente", Toast.LENGTH_SHORT).show();
                // Limpiar el EditText después de agregar la materia
                edtTxtAddMat.getText().clear();

                // Actualizar el ListView en la actividad anterior (MisGrupos)
                actualizarListView();
            } else {
                // Error al agregar la materia
                Toast.makeText(this, "La materia ya existe", Toast.LENGTH_SHORT).show();
            }
        } else {
            Toast.makeText(this, "Ingrese el nombre de la materia", Toast.LENGTH_SHORT).show();
        }
    }

    private void actualizarListView() {
        // Obtener la lista de materias desde la base de datos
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

        // Actualizar el ListView en la actividad anterior (MisGrupos)
        ListView listView = findViewById(R.id.lstvMaterias);
        listView.setAdapter(adapter);

        // Cerrar la conexión a la base de datos
        db.close();
    }

}
