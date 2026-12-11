package com.example.myapp;

import android.graphics.*;
import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    int f = 0, c = 0;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        TextView t = new TextView(this);
        t.setText("Hello World");
        t.setTextSize(30);
        Button font = new Button(this);
        font.setText("Change Font");
        Button color = new Button(this);
        color.setText("Change Colour");

        l.addView(t);
        l.addView(font);
        l.addView(color);
        setContentView(l);

        Typeface[] fonts = {Typeface.SERIF, Typeface.MONOSPACE, Typeface.DEFAULT_BOLD};
        int[] colors = {Color.RED, Color.GREEN, Color.BLUE};

        font.setOnClickListener(v -> {
            t.setTypeface(fonts[f]);
            t.setTextSize(30 + f * 10);
            f = (f + 1) % 3;
        });

        color.setOnClickListener(v -> {
            t.setTextColor(colors[c]);
            c = (c + 1) % 3;
        });
    }
}
