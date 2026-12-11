# Write a Mobile Application that creates an Alarm Clock

**Aim:** The user types the hour and minute. AlarmManager sets the alarm and, at that time, a BroadcastReceiver shows a message and plays the alarm sound.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Open app → manifests → AndroidManifest.xml and paste this just above the line <application:

```xml
<uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM" />
<uses-permission android:name="android.permission.USE_EXACT_ALARM" />
```

5. In the same file, paste this inside <application>, just above the line <activity:

```xml
<receiver android:name=".MainActivity$Alarm" />
```

6. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

7. Test it:
   - Type the hour (0-23) and a minute one minute from now (check the time at the top of the emulator) and tap Set Alarm.
   - Keep the app open. At that time the alarm sound plays and Wake up! Alarm ringing is shown.

## Code

### MainActivity.java
```java
package com.example.myapp;

import android.app.*;
import android.content.*;
import android.media.RingtoneManager;
import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText hour = new EditText(this);
        hour.setHint("Hour (0-23)");
        EditText min = new EditText(this);
        min.setHint("Minute");
        Button set = new Button(this);
        set.setText("Set Alarm");

        l.addView(hour);
        l.addView(min);
        l.addView(set);
        setContentView(l);

        set.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(hour.getText().toString()));
            cal.set(Calendar.MINUTE, Integer.parseInt(min.getText().toString()));
            cal.set(Calendar.SECOND, 0);

            PendingIntent pi = PendingIntent.getBroadcast(this, 0, new Intent(this, Alarm.class), PendingIntent.FLAG_IMMUTABLE);
            AlarmManager am = (AlarmManager) getSystemService(ALARM_SERVICE);
            am.setExact(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi);
            Toast.makeText(this, "Alarm set", Toast.LENGTH_SHORT).show();
        });
    }

    public static class Alarm extends BroadcastReceiver {
        public void onReceive(Context c, Intent i) {
            Toast.makeText(c, "Wake up! Alarm ringing", Toast.LENGTH_LONG).show();
            RingtoneManager.getRingtone(c, RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)).play();
        }
    }
}
```

## Output

**Alarm set**

<img src="output1.png" width="300">

**Alarm ringing at the set time**

<img src="output2.png" width="300">

## Troubleshooting
- **Alarm does not ring**: Check the two permission lines and the receiver line in AndroidManifest.xml, and pick a time in the future.
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
