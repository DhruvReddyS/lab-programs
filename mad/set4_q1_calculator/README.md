# Develop a Native Calculator Application

**Aim:** Two number fields and four buttons (+, -, *, /). The answer of the chosen operation is shown below.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → res → layout → activity_main.xml. Click Code at the top right, select all (Ctrl+A), delete, and paste activity_main.xml from below.

4. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - Enter two numbers and tap any of + - * /. The result appears below.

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
        android:id="@+id/num1"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Enter first number"
        android:inputType="numberDecimal" />

    <EditText
        android:id="@+id/num2"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Enter second number"
        android:inputType="numberDecimal" />

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal">

        <Button
            android:id="@+id/add"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="+" />

        <Button
            android:id="@+id/sub"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="-" />

        <Button
            android:id="@+id/mul"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="*" />

        <Button
            android:id="@+id/div"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="/" />
    </LinearLayout>

    <TextView
        android:id="@+id/result"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="20dp"
        android:text="Result: "
        android:textSize="24sp" />
</LinearLayout>
```

### MainActivity.java
```java
package com.example.myapp;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    TextView result;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        result = findViewById(R.id.result);

        findViewById(R.id.add).setOnClickListener(v -> calculate('+'));
        findViewById(R.id.sub).setOnClickListener(v -> calculate('-'));
        findViewById(R.id.mul).setOnClickListener(v -> calculate('*'));
        findViewById(R.id.div).setOnClickListener(v -> calculate('/'));
    }

    void calculate(char op) {
        double a = Double.parseDouble(num1.getText().toString());
        double b = Double.parseDouble(num2.getText().toString());
        double ans = 0;
        if (op == '+') ans = a + b;
        if (op == '-') ans = a - b;
        if (op == '*') ans = a * b;
        if (op == '/') ans = a / b;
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
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing line in AndroidManifest.xml or an id in Java that is not in activity_main.xml.
