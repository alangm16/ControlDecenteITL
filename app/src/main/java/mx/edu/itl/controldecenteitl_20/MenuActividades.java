package mx.edu.itl.controldecenteitl_20;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActividades extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.subject_menu2);

        // Obtener el nombre de la materia desde el intent
        Intent intent = getIntent();
        if (intent.hasExtra("nombreMateria")) {
            String nombreMateria = intent.getStringExtra("nombreMateria");
            // Establecer el texto del TextView con el nombre de la materia
            TextView txtViewTitMat = findViewById(R.id.txtViewTitMat);
            txtViewTitMat.setText(nombreMateria);
        }
    }

    public void btnAccionClick ( View v ) {
        if (v.getId() == R.id.btn_back_subjects_menu2) {
            Intent intent = new Intent(this, MisGrupos.class);
            startActivity(intent);
        }
    }
}
