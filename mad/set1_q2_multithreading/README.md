# Implement an application that implements Multithreading

**Aim:** Two threads run at the same time: Thread 1 counts up from 1 to 10 and Thread 2 counts down from 10 to 1, both updating the screen every second.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

5. Test it:
   - Tap Start Threads: both numbers change together every second, showing two threads running at once.

## Code

### MainActivity.java
```java
package com.example.myapp;

import android.os.Bundle;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(50, 150, 50, 50);

        TextView text1 = new TextView(this);
        text1.setText("Thread 1: 0");
        text1.setTextSize(24);

        TextView text2 = new TextView(this);
        text2.setText("Thread 2: 10");
        text2.setTextSize(24);

        Button startBtn = new Button(this);
        startBtn.setText("Start Threads");

        layout.addView(text1);
        layout.addView(text2);
        layout.addView(startBtn);
        setContentView(layout);

        startBtn.setOnClickListener(v -> {
            Thread t1 = new Thread(() -> {
                for (int i = 1; i <= 10; i++) {
                    int n = i;
                    runOnUiThread(() -> text1.setText("Thread 1: " + n));
                    try { Thread.sleep(1000); } catch (Exception e) { }
                }
            });

            Thread t2 = new Thread(() -> {
                for (int i = 10; i >= 1; i--) {
                    int n = i;
                    runOnUiThread(() -> text2.setText("Thread 2: " + n));
                    try { Thread.sleep(1000); } catch (Exception e) { }
                }
            });

            t1.start();
            t2.start();
        });
    }
}
```

## Output

**Before starting**

<img src="output1.png" width="300">

**Both threads running together**

<img src="output2.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
