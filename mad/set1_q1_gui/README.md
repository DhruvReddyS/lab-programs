# Develop an application that uses GUI components, Font and Colours

**Aim:** A TextView and two Buttons. Change Font switches the font style and size of the text; Change Colour switches its colour.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → res → layout → activity_main.xml. Click Code at the top right, select all (Ctrl+A), delete, and paste activity_main.xml from below.

4. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - Tap Change Font: the text changes to Serif, Monospace and Bold fonts and gets bigger each time.
   - Tap Change Colour: the text becomes red, green, blue, magenta, then black.

## Code

### activity_main.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:fitsSystemWindows="true">

    <TextView
        android:id="@+id/text"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Hello World"
        android:textSize="25sp" />

    <Button
        android:id="@+id/fontBtn"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="20dp"
        android:text="Change Font" />

    <Button
        android:id="@+id/colorBtn"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Change Colour" />
</LinearLayout>
```

### MainActivity.java
```java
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
```

## Output

**App started**

<img src="output1.png" width="300">

**After Change Font and Change Colour**

<img src="output2.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing line in AndroidManifest.xml or an id in Java that is not in activity_main.xml.
