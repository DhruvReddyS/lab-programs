package com.example.myapp;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(new MyView(this));
    }

    static class MyView extends View {
        Paint p = new Paint();

        MyView(Context c) {
            super(c);
        }

        protected void onDraw(Canvas c) {
            c.drawColor(Color.WHITE);
            p.setTextSize(50);
            p.setStrokeWidth(8);

            p.setColor(Color.BLACK);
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
            c.drawText("Point", 760, 1080, p);
        }
    }
}
