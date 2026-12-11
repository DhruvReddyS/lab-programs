# Implement an application that writes data to the SD Card

**Aim:** Text typed by the user is written to a file mydata.txt on the external storage (SD card) and read back from it.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

5. Test it:
   - Type some text and tap Write: a toast says Saved to SD card.
   - Tap Read: the file path and the saved text are shown.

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
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        EditText data = new EditText(this);
        data.setHint("Enter text to save");

        Button writeBtn = new Button(this);
        writeBtn.setText("Write");

        Button readBtn = new Button(this);
        readBtn.setText("Read");

        TextView result = new TextView(this);
        result.setTextSize(18);

        layout.addView(data);
        layout.addView(writeBtn);
        layout.addView(readBtn);
        layout.addView(result);
        setContentView(layout);

        File file = new File(getExternalFilesDir(null), "mydata.txt");

        writeBtn.setOnClickListener(v -> {
            try {
                FileOutputStream fos = new FileOutputStream(file);
                fos.write(data.getText().toString().getBytes());
                fos.close();
                Toast.makeText(this, "Saved to SD card", Toast.LENGTH_SHORT).show();
                data.setText("");
            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        readBtn.setOnClickListener(v -> {
            try {
                BufferedReader br = new BufferedReader(new FileReader(file));
                result.setText("File: " + file.getPath() + "\n\nData: " + br.readLine());
                br.close();
            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
```

## Output

**Write: saved to SD card**

<img src="output1.png" width="300">

**Read: data read back from the file**

<img src="output2.png" width="300">

## Troubleshooting
- **Where is the file?**: Android Studio → View → Tool Windows → Device Explorer → sdcard/Android/data/com.example.myapp/files/mydata.txt
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
