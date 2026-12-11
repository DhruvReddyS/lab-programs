# Develop an application that uses GPS Location Information

**Aim:** The app asks for location permission and shows the current latitude and longitude from the GPS provider, updating as the location changes.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Open app → manifests → AndroidManifest.xml and paste this just above the line <application:

```xml
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
```

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - Tap While using the app when it asks for location permission.
   - On the emulator, GPS has no real position: click ⋮ (More) on the emulator toolbar → Location, pick a place on the map and click Set Location. The latitude and longitude appear on the screen.

## Code

### MainActivity.java
```java
package com.example.myapp;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView text;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        text = new TextView(this);
        text.setText("Waiting for location...");
        text.setTextSize(22);
        text.setGravity(Gravity.CENTER);
        setContentView(text);

        requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        getLocation();
    }

    public void onRequestPermissionsResult(int code, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(code, permissions, results);
        getLocation();
    }

    void getLocation() {
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
            lm.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000, 1, location ->
                    text.setText("Latitude: " + location.getLatitude() + "\nLongitude: " + location.getLongitude()));
        }
    }
}
```

## Output

**Latitude and longitude from GPS**

<img src="output1.png" width="300">

## Troubleshooting
- **Stays on Waiting for location...**: Send a location from the emulator: ⋮ → Location → Set Location. On a real phone, turn on Location and stand near a window.
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
