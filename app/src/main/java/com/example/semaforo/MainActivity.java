package com.example.semaforo;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    //Declaracion de los recursos que necesitamos
    Button btnHilo;
    ImageView imgView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Vinculacion de xml con java
        btnHilo = findViewById(R.id.btnHilo);
        imgView = findViewById(R.id.imgView);

        //Invocar evento Click -> OnClick()
        btnHilo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Thread thread = new Thread(new Runnable() {
                    @Override
                    public void run() {
                            try {
                                Thread.sleep(5000);
                                runOnUiThread(new Runnable() {
                                    @Override
                                    public void run() {
                                        imgView.setImageDrawable(getResources().getDrawable(R.drawable.circulo_rojo, getTheme()));
                                    }
                                });
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }
                    }
                });
                thread.start();
            }
        });
    }
}