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
    ImageView imgView1;
    ImageView imgView2;
    ImageView imgView3;
    ImageView imgView4;
    ImageView imgView5;
    ImageView imgView6;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //Vinculacion de xml con java
        btnHilo = findViewById(R.id.btnHilo);
        imgView1 = findViewById(R.id.imgView1);
        imgView2 = findViewById(R.id.imgView2);
        imgView3 = findViewById(R.id.imgView3);
        imgView4 = findViewById(R.id.imgView4);
        imgView5 = findViewById(R.id.imgView5);
        imgView6 = findViewById(R.id.imgView6);




        //Invocar evento Click -> OnClick()
        btnHilo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Thread thread1 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                imgView1.setImageDrawable(getResources().getDrawable(R.drawable.circulo_rojo, getTheme()));
                                imgView2.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                                imgView3.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                            }
                        });
                            try {
                                Thread.sleep(5000);
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                imgView1.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                                imgView2.setImageDrawable(getResources().getDrawable(R.drawable.circulo_amarillo, getTheme()));
                                imgView3.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                            }
                        });
                            try {
                                Thread.sleep((5000));
                            } catch (InterruptedException e) {
                                throw new RuntimeException(e);
                            }

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                imgView1.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                                imgView2.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                                imgView3.setImageDrawable(getResources().getDrawable(R.drawable.circulo_verde, getTheme()));
                            }
                        });
                        try {
                            Thread.sleep((5000));
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }

                    }
                });
                thread1.start();

                Thread thread2 = new Thread(new Runnable() {
                    @Override
                    public void run() {
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                imgView4.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                                imgView5.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                                imgView6.setImageDrawable(getResources().getDrawable(R.drawable.circulo_verde, getTheme()));
                            }
                        });
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e)
                        {
                            throw new RuntimeException(e);
                        }

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                imgView4.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                                imgView5.setImageDrawable(getResources().getDrawable(R.drawable.circulo_amarillo, getTheme()));
                                imgView6.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                            }

                        });
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e)
                        {
                            throw new RuntimeException(e);
                        }

                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {
                                imgView4.setImageDrawable(getResources().getDrawable(R.drawable.circulo_rojo, getTheme()));
                                imgView5.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                                imgView6.setImageDrawable(getResources().getDrawable(R.drawable.circulo1, getTheme()));
                            }
                        });
                        try {
                            Thread.sleep(5000);
                        } catch (InterruptedException e)
                        {
                            throw new RuntimeException(e);
                        }

                    }
                });
                thread2.start();
            }
        });
    }
}