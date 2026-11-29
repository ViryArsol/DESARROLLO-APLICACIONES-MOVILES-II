package com.example.ringtons;

import android.content.Intent;
import android.os.Bundle;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import android.os.Handler;
import android.os.Looper;


public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main);

        //Agregar animaciones: de arriba a bajo y abajo arriba
        Animation animacion1 = AnimationUtils.loadAnimation(this, R.anim.desplazamiento_arribabajo);
        Animation animacion2 = AnimationUtils.loadAnimation(this, R.anim.desplazamiento_abajoarriba);

        TextView audiotextview = findViewById(R.id.audiotextView);
        ImageView iconoimageview = findViewById(R.id.iconoimageView);

        audiotextview.setAnimation(animacion1);
        iconoimageview.setAnimation(animacion2);

        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
                    public void run() {
                        Intent intent = new Intent(MainActivity.this, ViewActivity.class);
                        startActivity(intent);
                        finish();
            }
        }, 6000);

    }
}