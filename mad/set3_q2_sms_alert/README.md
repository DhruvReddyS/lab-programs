# Implement an application that creates an alert upon receiving a message in Android

**Aim:** A BroadcastReceiver listens for incoming SMS and shows an AlertDialog with the sender's number and the message.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Open app → manifests → AndroidManifest.xml and paste this just above the line <application:

```xml
<uses-permission android:name="android.permission.RECEIVE_SMS" />
```

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - Tap Allow when it asks for SMS permission.
   - Send an SMS to the emulator: click ⋮ (More) on the emulator toolbar → Phone, type any message and click Send Message. An alert pops up in the app.

## Code

### MainActivity.java
```java
package com.example.myapp;

import android.Manifest;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.view.Gravity;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    BroadcastReceiver receiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            SmsMessage[] msgs = Telephony.Sms.Intents.getMessagesFromIntent(intent);
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("New Message")
                    .setMessage("From: " + msgs[0].getOriginatingAddress() + "\n\n" + msgs[0].getMessageBody())
                    .setPositiveButton("OK", null)
                    .show();
        }
    };

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView text = new TextView(this);
        text.setText("Waiting for SMS...");
        text.setTextSize(22);
        text.setGravity(Gravity.CENTER);
        setContentView(text);

        requestPermissions(new String[]{Manifest.permission.RECEIVE_SMS}, 1);
        registerReceiver(receiver, new IntentFilter("android.provider.Telephony.SMS_RECEIVED"));
    }

    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(receiver);
    }
}
```

## Output

**Waiting for an SMS**

<img src="output1.png" width="300">

**Alert after the SMS arrives**

<img src="output2.png" width="300">

## Troubleshooting
- **No alert appears**: Check that you allowed the SMS permission. If you tapped Don't allow, uninstall the app from the emulator and run again.
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
