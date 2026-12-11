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

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        EditText name = new EditText(this);
        name.setHint("Enter your name");

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        Button submitBtn = new Button(this);
        submitBtn.setText("Submit");

        Button clearBtn = new Button(this);
        clearBtn.setText("Clear");

        TextView result = new TextView(this);
        result.setTextSize(22);

        row.addView(submitBtn);
        row.addView(clearBtn);
        layout.addView(name);
        layout.addView(row);
        layout.addView(result);
        setContentView(layout);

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
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
