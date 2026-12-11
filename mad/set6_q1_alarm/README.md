# Write a Mobile Application that creates an Alarm Clock

**Aim:** The user picks a time on a TimePicker. AlarmManager sets the alarm and, at that time, a BroadcastReceiver shows a message and plays the alarm sound.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → res → layout → activity_main.xml. Click Code at the top right, select all (Ctrl+A), delete, and paste activity_main.xml from below.

4. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

5. Open app → manifests → AndroidManifest.xml and paste this just above the line <application:

```xml
<uses-permission android:name="android.permission.SCHEDULE_EXACT_ALARM" />
<uses-permission android:name="android.permission.USE_EXACT_ALARM" />
```

6. In the same file, paste this inside <application>, just above the line <activity:

```xml
<receiver android:name=".MainActivity$AlarmReceiver" />
```

7. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

8. Test it:
   - Pick a time one minute from now and tap Set Alarm.
   - Keep the app open. At that time the alarm sound plays and Wake up! Alarm ringing is shown.

## Code

### activity_main.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center"
    android:fitsSystemWindows="true">

    <TimePicker
        android:id="@+id/timePicker"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:timePickerMode="spinner" />

    <Button
        android:id="@+id/setBtn"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Set Alarm" />
</LinearLayout>
```

### MainActivity.java
```java
package com.example.myapp;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.media.RingtoneManager;
import android.os.Bundle;
import android.widget.TimePicker;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TimePicker timePicker = findViewById(R.id.timePicker);

        findViewById(R.id.setBtn).setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, timePicker.getHour());
            cal.set(Calendar.MINUTE, timePicker.getMinute());
            cal.set(Calendar.SECOND, 0);
            if (cal.getTimeInMillis() < System.currentTimeMillis()) {
                cal.add(Calendar.DAY_OF_MONTH, 1);
            }

            Intent intent = new Intent(this, AlarmReceiver.class);
            PendingIntent pi = PendingIntent.getBroadcast(this, 0, intent, PendingIntent.FLAG_IMMUTABLE);
            AlarmManager am = (AlarmManager) getSystemService(ALARM_SERVICE);
            am.setExact(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi);

            Toast.makeText(this, "Alarm set for " + timePicker.getHour() + ":" + timePicker.getMinute(), Toast.LENGTH_SHORT).show();
        });
    }

    public static class AlarmReceiver extends BroadcastReceiver {
        public void onReceive(Context context, Intent intent) {
            Toast.makeText(context, "Wake up! Alarm ringing", Toast.LENGTH_LONG).show();
            RingtoneManager.getRingtone(context, RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)).play();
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
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing line in AndroidManifest.xml or an id in Java that is not in activity_main.xml.
