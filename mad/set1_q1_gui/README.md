# Develop an application that uses GUI components, Font and Colours

**Aim:** A TextView and two Buttons. Change Font switches the font style and size of the text; Change Colour switches its colour.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

5. Test it:
   - Tap Change Font: the text changes to Serif, Monospace and Bold fonts and gets bigger each time.
   - Tap Change Colour: the text becomes red, green, blue, magenta, then black.

## Code

### MainActivity.java
```java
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
```

## Output

**App started**

<img src="output1.png" width="300">

**After Change Font and Change Colour**

<img src="output2.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
