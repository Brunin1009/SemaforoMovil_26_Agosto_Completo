package com.example.semaforomovil;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;

public class MainActivity extends AppCompatActivity {

    AppCompatImageView circleRed, circleYellow, circleGreen;
    AppCompatImageView circleRed2, circleYellow2, circleGreen2;
    Button btnStartStop;

    private boolean isRunning = false;
    private Thread hiloSemaforo;
    private int currentState = 0; // 0=R/V, 1=A/A, 2=V/R, 3=A/A

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Referencias a los círculos del semáforo 1
        circleRed = findViewById(R.id.circleRed);
        circleYellow = findViewById(R.id.circleYellow);
        circleGreen = findViewById(R.id.circleGreen);

        // Referencias a los círculos del semáforo 2
        circleRed2 = findViewById(R.id.circleRed2);
        circleYellow2 = findViewById(R.id.circleYellow2);
        circleGreen2 = findViewById(R.id.circleGreen2);

        btnStartStop = findViewById(R.id.btnStartStop);

        setAllCirclesGray(); // Inicializa todos en gris

        btnStartStop.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!isRunning) {
                    iniciarSemaforo();
                } else {
                    detenerSemaforo();
                }
            }
        });
    }

    // Apagar todos los círculos
    private void setAllCirclesGray() {
        setCircleColor(circleRed, Color.GRAY);
        setCircleColor(circleYellow, Color.GRAY);
        setCircleColor(circleGreen, Color.GRAY);

        setCircleColor(circleRed2, Color.GRAY);
        setCircleColor(circleYellow2, Color.GRAY);
        setCircleColor(circleGreen2, Color.GRAY);
    }

    // Cambiar el color de un círculo
    private void setCircleColor(AppCompatImageView circle, int color) {
        GradientDrawable background = (GradientDrawable) circle.getBackground().mutate();
        background.setColor(color);
        circle.setBackground(background);
    }

    // Iniciar semáforo
    private void iniciarSemaforo() {
        isRunning = true;
        currentState = 0; // Reinicia ciclo
        btnStartStop.setText("Detener Semáforo");

        hiloSemaforo = new Thread(new Runnable() {
            @Override
            public void run() {
                while (isRunning) {
                    final int state = currentState;

                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {
                            switch (state) {
                                case 0: // S1: Rojo | S2: Verde
                                    setCircleColor(circleRed, Color.RED);
                                    setCircleColor(circleYellow, Color.GRAY);
                                    setCircleColor(circleGreen, Color.GRAY);

                                    setCircleColor(circleRed2, Color.GRAY);
                                    setCircleColor(circleYellow2, Color.GRAY);
                                    setCircleColor(circleGreen2, Color.GREEN);
                                    break;
                                case 1: // Ambos en amarillo
                                    setCircleColor(circleRed, Color.GRAY);
                                    setCircleColor(circleYellow, Color.YELLOW);
                                    setCircleColor(circleGreen, Color.GRAY);

                                    setCircleColor(circleRed2, Color.GRAY);
                                    setCircleColor(circleYellow2, Color.YELLOW);
                                    setCircleColor(circleGreen2, Color.GRAY);
                                    break;
                                case 2: // S1: Verde | S2: Rojo
                                    setCircleColor(circleRed, Color.GRAY);
                                    setCircleColor(circleYellow, Color.GRAY);
                                    setCircleColor(circleGreen, Color.GREEN);

                                    setCircleColor(circleRed2, Color.RED);
                                    setCircleColor(circleYellow2, Color.GRAY);
                                    setCircleColor(circleGreen2, Color.GRAY);
                                    break;
                                case 3: // Ambos en amarillo
                                    setCircleColor(circleRed, Color.GRAY);
                                    setCircleColor(circleYellow, Color.YELLOW);
                                    setCircleColor(circleGreen, Color.GRAY);

                                    setCircleColor(circleRed2, Color.GRAY);
                                    setCircleColor(circleYellow2, Color.YELLOW);
                                    setCircleColor(circleGreen2, Color.GRAY);
                                    break;
                            }
                        }
                    });

                    currentState = (currentState + 1) % 4;

                    try {
                        Thread.sleep(5000); // Espera 5 segundos por estado
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }

                // Al detenerse, reinicia los semáforos en la UI
                runOnUiThread(new Runnable() {
                    @Override
                    public void run() {
                        setAllCirclesGray();
                        btnStartStop.setText("Iniciar Semáforo");
                        currentState = 0;
                    }
                });
            }
        });

        hiloSemaforo.start();
    }

    // Detener semáforo
    private void detenerSemaforo() {
        isRunning = false;
        // El hilo se detendrá al finalizar la iteración actual
    }
}
