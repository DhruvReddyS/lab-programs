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
```

## Output

**App started**

<img src="output1.png" width="300">

**After Change Font and Change Colour**

<img src="output2.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
