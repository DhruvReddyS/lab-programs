package com.example.myapp;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        TextView t1 = new TextView(this);
        t1.setTextSize(24);
        TextView t2 = new TextView(this);
        t2.setTextSize(24);
        Button start = new Button(this);
        start.setText("Start Threads");

        l.addView(t1);
        l.addView(t2);
        l.addView(start);
        setContentView(l);

        start.setOnClickListener(v -> {
            new Thread(() -> {
                for (int i = 1; i <= 10; i++) {
                    int n = i;
                    runOnUiThread(() -> t1.setText("Thread 1: " + n));
                    SystemClock.sleep(1000);
                }
            }).start();

            new Thread(() -> {
                for (int i = 10; i >= 1; i--) {
                    int n = i;
                    runOnUiThread(() -> t2.setText("Thread 2: " + n));
                    SystemClock.sleep(1000);
                }
            }).start();
        });
    }
}
