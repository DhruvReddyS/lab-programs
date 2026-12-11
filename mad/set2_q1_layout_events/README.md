# Develop an application that uses Layout Managers and Event Listeners

**Aim:** A vertical LinearLayout holds an EditText, a horizontal LinearLayout with two Buttons, and a TextView. Click listeners on the buttons react to the user.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → res → layout → activity_main.xml. Click Code at the top right, select all (Ctrl+A), delete, and paste activity_main.xml from below.

4. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - Type a name and tap Submit: it shows Welcome with the name and a toast.
   - Tap Clear: the name and message are cleared.

## Code

### activity_main.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:layout_margin="20dp"
    android:fitsSystemWindows="true">

    <EditText
        android:id="@+id/name"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Enter your name" />

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal">

        <Button
            android:id="@+id/submitBtn"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Submit" />

        <Button
            android:id="@+id/clearBtn"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Clear" />
    </LinearLayout>

    <TextView
        android:id="@+id/result"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="20dp"
        android:textSize="22sp" />
</LinearLayout>
```

### MainActivity.java
```java
package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText name = findViewById(R.id.name);
        Button submitBtn = findViewById(R.id.submitBtn);
        Button clearBtn = findViewById(R.id.clearBtn);
        TextView result = findViewById(R.id.result);

        submitBtn.setOnClickListener(v -> {
            result.setText("Welcome " + name.getText().toString());
            Toast.makeText(this, "Submit clicked", Toast.LENGTH_SHORT).show();
        });

        clearBtn.setOnClickListener(v -> {
            name.setText("");
            result.setText("");
            Toast.makeText(this, "Clear clicked", Toast.LENGTH_SHORT).show();
        });
    }
}
```

## Output

**Name entered and Submit clicked**

<img src="output1.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing line in AndroidManifest.xml or an id in Java that is not in activity_main.xml.
