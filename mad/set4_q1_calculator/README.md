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

import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    TextView result;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        num1 = new EditText(this);
        num1.setHint("Enter first number");
        num1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

        num2 = new EditText(this);
        num2.setHint("Enter second number");
        num2.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

        LinearLayout row = new LinearLayout(this);
        String[] ops = {"+", "-", "*", "/"};
        for (String op : ops) {
            Button b = new Button(this);
            b.setText(op);
            b.setOnClickListener(v -> calculate(op));
            row.addView(b);
        }

        result = new TextView(this);
        result.setText("Result: ");
        result.setTextSize(24);

        layout.addView(num1);
        layout.addView(num2);
        layout.addView(row);
        layout.addView(result);
        setContentView(layout);
    }

    void calculate(String op) {
        double a = Double.parseDouble(num1.getText().toString());
        double b = Double.parseDouble(num2.getText().toString());
        double ans = 0;
        if (op.equals("+")) ans = a + b;
        if (op.equals("-")) ans = a - b;
        if (op.equals("*")) ans = a * b;
        if (op.equals("/")) ans = a / b;
        result.setText("Result: " + ans);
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
