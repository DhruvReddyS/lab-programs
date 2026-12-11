# Develop a Native Calculator Application

**Aim:** Two number fields and four buttons (+, -, *, /). The answer of the chosen operation is shown below.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

5. Test it:
   - Enter two numbers and tap any of + - * /. The result appears below.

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

        EditText n1 = new EditText(this);
        n1.setHint("First number");
        EditText n2 = new EditText(this);
        n2.setHint("Second number");
        TextView t = new TextView(this);
        t.setTextSize(24);

        LinearLayout row = new LinearLayout(this);
        String[] ops = {"+", "-", "*", "/"};
        for (String op : ops) {
            Button btn = new Button(this);
            btn.setText(op);
            row.addView(btn);
            btn.setOnClickListener(v -> {
                double x = Double.parseDouble(n1.getText().toString());
                double y = Double.parseDouble(n2.getText().toString());
                double ans = 0;
                if (op.equals("+")) ans = x + y;
                if (op.equals("-")) ans = x - y;
                if (op.equals("*")) ans = x * y;
                if (op.equals("/")) ans = x / y;
                t.setText("Result: " + ans);
            });
        }

        l.addView(n1);
        l.addView(n2);
        l.addView(row);
        l.addView(t);
        setContentView(l);
    }
}
```

## Output

**25 + 5**

<img src="output1.png" width="300">

**25 / 5**

<img src="output2.png" width="300">

## Troubleshooting
- **App stops when a button is tapped**: Both number boxes must have a number before tapping an operation.
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
