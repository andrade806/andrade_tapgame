package com.example.rolanandrade;

import android.app.AlertDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private RelativeLayout mainLayout;
    private TextView scoreText, timerText;
    private Button resetBtn, exitBtn, timerModeBtn, startTimerBtn;

    private int score = 0;
    private int selectedTime = 30;

    private CountDownTimer timer;
    private boolean isGameRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        mainLayout = findViewById(R.id.mainLayout);
        scoreText = findViewById(R.id.scoreText);
        timerText = findViewById(R.id.timerText);
        resetBtn = findViewById(R.id.resetBtn);
        exitBtn = findViewById(R.id.exitBtn);
        timerModeBtn = findViewById(R.id.timerModeBtn);
        startTimerBtn = findViewById(R.id.startTimerBtn);

        mainLayout.setOnTouchListener(new View.OnTouchListener() {

            private long startTime;

            @Override
            public boolean onTouch(View v, MotionEvent event) {

                if (!isGameRunning) return false;

                switch (event.getAction()) {

                    case MotionEvent.ACTION_DOWN:
                        startTime = System.currentTimeMillis();
                        return true;

                    case MotionEvent.ACTION_MOVE:
                        changeColor();
                        return true;

                    case MotionEvent.ACTION_UP:
                        long duration = System.currentTimeMillis() - startTime;

                        if (duration < 200) {
                            score++;
                            scoreText.setText("Score: " + score);
                            changeColor();
                        } else {
                            mainLayout.setBackgroundColor(Color.BLACK);
                        }
                        return true;
                }
                return false;
            }
        });

        timerModeBtn.setOnClickListener(v -> {
            String[] options = {"30 seconds", "1 minute", "2 minutes", "3 minutes", "5 minutes"};

            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle("Select Timer");

            builder.setItems(options, (dialog, which) -> {

                switch (which) {
                    case 0: selectedTime = 30; break;
                    case 1: selectedTime = 60; break;
                    case 2: selectedTime = 120; break;
                    case 3: selectedTime = 180; break;
                    case 4: selectedTime = 300; break;
                }

                timerText.setText("Time: " + selectedTime);
            });

            builder.show();
        });

        startTimerBtn.setOnClickListener(v -> {

            if (timer != null) {
                timer.cancel();
            }

            score = 0;
            scoreText.setText("Score: 0");

            isGameRunning = true;

            startTimer(selectedTime);
        });

        resetBtn.setOnClickListener(v -> {

            if (timer != null) {
                timer.cancel();
            }

            score = 0;
            scoreText.setText("Score: 0");

            isGameRunning = false;
            timerText.setText("Time: " + selectedTime);
        });

        exitBtn.setOnClickListener(v -> finish());
    }

    private void changeColor() {
        int color = Color.rgb(
                (int)(Math.random() * 256),
                (int)(Math.random() * 256),
                (int)(Math.random() * 256)
        );
        mainLayout.setBackgroundColor(color);
    }

    private void startTimer(int seconds) {
        timer = new CountDownTimer(seconds * 1000, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                timerText.setText("Time: " + millisUntilFinished / 1000);
            }

            @Override
            public void onFinish() {
                timerText.setText("Time's up!");
                isGameRunning = false;

                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("Game Over")
                        .setMessage("Your Score: " + score)
                        .setPositiveButton("OK", null)
                        .show();
            }
        }.start();
    }
}