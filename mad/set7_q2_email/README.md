# Develop an Android application to send an Email

**Aim:** The user types the To address, subject and message. An ACTION_SEND intent opens an email app with everything filled in.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

5. Test it:
   - Fill in To, Subject and Message and tap Send Email.
   - Pick Gmail from the list. Gmail opens with the email ready; tap send.

## Code

### MainActivity.java
```java
package com.example.myapp;

import android.content.Intent;
import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText to = new EditText(this);
        to.setHint("To");
        EditText sub = new EditText(this);
        sub.setHint("Subject");
        EditText msg = new EditText(this);
        msg.setHint("Message");
        Button send = new Button(this);
        send.setText("Send Email");

        l.addView(to);
        l.addView(sub);
        l.addView(msg);
        l.addView(send);
        setContentView(l);

        send.setOnClickListener(v -> {
            Intent i = new Intent(Intent.ACTION_SEND);
            i.setType("message/rfc822");
            i.putExtra(Intent.EXTRA_EMAIL, new String[]{to.getText().toString()});
            i.putExtra(Intent.EXTRA_SUBJECT, sub.getText().toString());
            i.putExtra(Intent.EXTRA_TEXT, msg.getText().toString());
            startActivity(Intent.createChooser(i, "Send Email"));
        });
    }
}
```

## Output

**Email details filled in**

<img src="output1.png" width="300">

**Choosing the email app**

<img src="output2.png" width="300">

## Troubleshooting
- **No email app in the list**: Sign in to Gmail on the emulator (Play Store image) or test on a real phone.
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
