package mx.edu.itl.controldecenteitl_20;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

public class splash_activity extends MainActivity{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_activity);

        //Hacer la tansicion al MainActivity despues de 2 seg.
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent=new Intent(splash_activity.this,MainActivity.class);
                startActivity(intent);
                finish();
            }
        },2000);
    }
}
