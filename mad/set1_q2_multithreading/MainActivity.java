package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView text1 = findViewById(R.id.text1);
        TextView text2 = findViewById(R.id.text2);
        Button startBtn = findViewById(R.id.startBtn);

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
