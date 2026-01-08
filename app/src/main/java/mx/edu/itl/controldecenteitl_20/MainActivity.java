package mx.edu.itl.controldecenteitl_20;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void btnAccionClick ( View v ) {
        if ( v.getId() == R.id.btn_group) {
            Intent intent = new Intent(this, MisGrupos.class );
            startActivity( intent );
        } else if ( v.getId() == R.id.btn_info) {
            Intent intent = new Intent(this, AcercaDe.class );
            startActivity( intent );
        }
    }
}