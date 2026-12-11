package com.example.myapp;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(50, 150, 50, 50);

        TextView text1 = new TextView(this);
        text1.setText("Thread 1: 0");
        text1.setTextSize(24);

        TextView text2 = new TextView(this);
        text2.setText("Thread 2: 10");
        text2.setTextSize(24);

        Button startBtn = new Button(this);
        startBtn.setText("Start Threads");

        layout.addView(text1);
        layout.addView(text2);
        layout.addView(startBtn);
        setContentView(layout);

        startBtn.setOnClickListener(v -> {
            Thread t1 = new Thread(() -> {
                for (int i = 1; i <= 10; i++) {
                    int n = i;
                    runOnUiThread(() -> text1.setText("Thread 1: " + n));
                    try { Thread.sleep(1000); } catch (Exception e) { }
                }
            });

            Thread t2 = new Thread(() -> {
                for (int i = 10; i >= 1; i--) {
                    int n = i;
                    runOnUiThread(() -> text2.setText("Thread 2: " + n));
                    try { Thread.sleep(1000); } catch (Exception e) { }
                }
            });

            t1.start();
            t2.start();
        });
    }
}
