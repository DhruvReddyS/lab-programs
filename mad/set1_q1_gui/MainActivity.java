package com.example.myapp;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    int f = 0;
    int c = 0;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView text = findViewById(R.id.text);
        Button fontBtn = findViewById(R.id.fontBtn);
        Button colorBtn = findViewById(R.id.colorBtn);

        int[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.MAGENTA, Color.BLACK};
        Typeface[] fonts = {Typeface.DEFAULT, Typeface.SERIF, Typeface.MONOSPACE, Typeface.DEFAULT_BOLD};

        fontBtn.setOnClickListener(v -> {
            f = (f + 1) % fonts.length;
            text.setTypeface(fonts[f]);
            text.setTextSize(25 + f * 5);
        });

        colorBtn.setOnClickListener(v -> {
            text.setTextColor(colors[c]);
            c = (c + 1) % colors.length;
        });
    }
}
