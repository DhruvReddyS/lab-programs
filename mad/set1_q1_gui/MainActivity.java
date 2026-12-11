package com.example.myapp;

import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    int f = 0;
    int c = 0;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(50, 150, 50, 50);

        TextView text = new TextView(this);
        text.setText("Hello World");
        text.setTextSize(25);
        text.setGravity(Gravity.CENTER);

        Button fontBtn = new Button(this);
        fontBtn.setText("Change Font");

        Button colorBtn = new Button(this);
        colorBtn.setText("Change Colour");

        layout.addView(text);
        layout.addView(fontBtn);
        layout.addView(colorBtn);
        setContentView(layout);

        Typeface[] fonts = {Typeface.DEFAULT, Typeface.SERIF, Typeface.MONOSPACE, Typeface.DEFAULT_BOLD};
        int[] colors = {Color.RED, Color.GREEN, Color.BLUE, Color.MAGENTA, Color.BLACK};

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
