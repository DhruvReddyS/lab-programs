# Develop an Android application that makes use of Notification Manager

**Aim:** The NotificationManager creates a notification channel and shows a notification with the message typed by the user.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Open app → manifests → AndroidManifest.xml and paste this just above the line <application:

```xml
<uses-permission android:name="android.permission.POST_NOTIFICATIONS" />
```

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - Tap Allow when it asks for notification permission.
   - Type a message and tap Show Notification. The notification appears at the top; pull down the status bar to see it.

## Code

### MainActivity.java
```java
package com.example.myapp;

import android.Manifest;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        EditText message = new EditText(this);
        message.setHint("Enter notification message");

        Button notifyBtn = new Button(this);
        notifyBtn.setText("Show Notification");

        layout.addView(message);
        layout.addView(notifyBtn);
        setContentView(layout);

        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 33) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        }
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(new NotificationChannel("ch1", "My Channel", NotificationManager.IMPORTANCE_HIGH));
        }

        notifyBtn.setOnClickListener(v -> {
            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "ch1")
                    .setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setContentTitle("New Notification")
                    .setContentText(message.getText().toString());
            nm.notify(1, builder.build());
        });
    }
}
```

## Output

**Notification shown at the top**

<img src="output1.png" width="300">

## Troubleshooting
- **No notification appears**: Allow notifications: long-press the app icon → App info → Notifications → On.
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
