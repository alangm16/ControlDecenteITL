package mx.edu.itl.controldecenteitl_20;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditarActividad extends AppCompatActivity {
    private String nombreMateria;
    private EditText edtTxtAddMat;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.subject_edit);

        // Obtener el nombre de la materia de los extras del Intent
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("nombreMateria")) {
            nombreMateria = intent.getStringExtra("nombreMateria");
        }

        // Configurar el EditText con el nombre de la materia
        edtTxtAddMat = findViewById(R.id.edtTxtAddMat);
        edtTxtAddMat.setText(nombreMateria);
    }

    public void btnAccionClick ( View v ) {
        if (v.getId() == R.id.btn_back_subjects_menu) {
            Intent intent = new Intent(this, MisGrupos.class);
            startActivity(intent);
        } else if ( v.getId() == R.id.btnEditMat ) {
            // Obtener el nuevo nombre de la materia
            String nuevoNombreMateria = edtTxtAddMat.getText().toString();

            // Validar que el nuevo nombre no esté vacío
            if (!TextUtils.isEmpty(nuevoNombreMateria)) {
                // Actualizar el nombre de la materia en la base de datos
                DatabaseHelper dbHelper = new DatabaseHelper(this);
                dbHelper.editarMateria(nombreMateria, nuevoNombreMateria);
                dbHelper.close();

                // Volver a la actividad anterior
                Intent intent = new Intent(this, MisGrupos.class);
                startActivity(intent);
            } else {
                // Mostrar un mensaje de error si el nuevo nombre está vacío
                Toast.makeText(this, "Ingrese un nombre válido", Toast.LENGTH_SHORT).show();
            }
        } else if ( v.getId() == R.id.btnElimMat ) {
            // Eliminar la materia de la base de datos
            DatabaseHelper dbHelper = new DatabaseHelper(this);
            dbHelper.eliminarMateria(nombreMateria);
            dbHelper.close();

            // Volver a la actividad anterior
            Intent intent = new Intent(this, MisGrupos.class);
            startActivity(intent);
        }
    }
}
