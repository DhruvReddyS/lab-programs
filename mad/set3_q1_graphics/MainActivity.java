package com.example.myapp;

import android.content.Context;
import android.graphics.*;
import android.os.*;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(new MyView(this));
    }

    static class MyView extends View {
        MyView(Context c) {
            super(c);
        }

        protected void onDraw(Canvas c) {
            Paint p = new Paint();
            p.setTextSize(50);
            p.setStrokeWidth(10);

            c.drawText("Graphical Primitives", 150, 250, p);

            p.setColor(Color.RED);
            c.drawCircle(300, 500, 150, p);

            p.setColor(Color.BLUE);
            c.drawRect(550, 350, 900, 650, p);

            p.setColor(Color.GREEN);
            c.drawLine(150, 800, 900, 800, p);

            p.setColor(Color.MAGENTA);
            c.drawOval(150, 900, 600, 1150, p);

            p.setColor(Color.BLACK);
            p.setStrokeWidth(25);
            c.drawPoint(800, 1000, p);
        }
    }
}
