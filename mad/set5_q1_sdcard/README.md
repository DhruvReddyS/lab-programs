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

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.*;
import java.util.Scanner;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText data = new EditText(this);
        data.setHint("Enter text");
        Button write = new Button(this);
        write.setText("Write");
        Button read = new Button(this);
        read.setText("Read");
        TextView t = new TextView(this);
        t.setTextSize(20);

        l.addView(data);
        l.addView(write);
        l.addView(read);
        l.addView(t);
        setContentView(l);

        File file = new File(getExternalFilesDir(null), "mydata.txt");

        write.setOnClickListener(v -> {
            try {
                FileWriter w = new FileWriter(file);
                w.write(data.getText().toString());
                w.close();
                Toast.makeText(this, "Saved to SD card", Toast.LENGTH_SHORT).show();
            } catch (Exception e) { }
        });

        read.setOnClickListener(v -> {
            try {
                Scanner s = new Scanner(file);
                t.setText("File: " + file + "\n\nData: " + s.nextLine());
            } catch (Exception e) { }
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
