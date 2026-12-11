# Develop an application that uses Layout Managers and Event Listeners

**Aim:** A vertical LinearLayout (made in Java) holds an EditText, a horizontal LinearLayout with two Buttons, and a TextView. Click listeners on the buttons react to the user.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

5. Test it:
   - Type a name and tap Submit: it shows Welcome with the name and a toast.
   - Tap Clear: the name and message are cleared.

## Code

### MainActivity.java
```java
package com.example.myapp;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText name = new EditText(this);
        name.setHint("Name");
        Button submit = new Button(this);
        submit.setText("Submit");
        Button clear = new Button(this);
        clear.setText("Clear");
        TextView t = new TextView(this);
        t.setTextSize(24);

        LinearLayout row = new LinearLayout(this);
        row.addView(submit);
        row.addView(clear);

        l.addView(name);
        l.addView(row);
        l.addView(t);
        setContentView(l);

        submit.setOnClickListener(v -> {
            t.setText("Welcome " + name.getText());
            Toast.makeText(this, "Submit clicked", Toast.LENGTH_SHORT).show();
        });

        clear.setOnClickListener(v -> {
            name.setText("");
            t.setText("");
            Toast.makeText(this, "Clear clicked", Toast.LENGTH_SHORT).show();
        });
    }
}
```

## Output

**Name entered and Submit clicked**

<img src="output1.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
