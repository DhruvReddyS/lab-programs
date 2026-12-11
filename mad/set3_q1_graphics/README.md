# Write an application that draws basic Graphical Primitives on the screen in Android

**Aim:** A custom View draws text, a circle, a rectangle, a line, an oval and a point on a Canvas using Paint.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

5. Test it:
   - The shapes appear as soon as the app opens.

## Code

### MainActivity.java
```java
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
```

## Output

**Text, circle, rectangle, line, oval and point**

<img src="output1.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
