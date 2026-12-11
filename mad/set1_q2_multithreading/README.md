# Implement an application that implements Multithreading

**Aim:** Two threads run at the same time: Thread 1 counts up from 1 to 10 and Thread 2 counts down from 10 to 1, both updating the screen every second.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → res → layout → activity_main.xml. Click Code at the top right, select all (Ctrl+A), delete, and paste activity_main.xml from below.

4. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - Tap Start Threads: both numbers change together every second, showing two threads running at once.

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
        android:id="@+id/text1"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Thread 1: 0"
        android:textSize="24sp" />

    <TextView
        android:id="@+id/text2"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Thread 2: 10"
        android:textSize="24sp" />

    <Button
        android:id="@+id/startBtn"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="20dp"
        android:text="Start Threads" />
</LinearLayout>
```

### MainActivity.java
```java
package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView text1 = findViewById(R.id.text1);
        TextView text2 = findViewById(R.id.text2);
        Button startBtn = findViewById(R.id.startBtn);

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
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing line in AndroidManifest.xml or an id in Java that is not in activity_main.xml.
