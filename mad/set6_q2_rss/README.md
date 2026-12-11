# Develop an application that makes use of RSS Feed

**Aim:** The app downloads the BBC News RSS feed in a background thread, reads every title with XmlPullParser and shows them in a ListView.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Open app → manifests → AndroidManifest.xml and paste this just above the line <application:

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - The news titles load a few seconds after the app opens. The emulator needs internet.

## Code

### MainActivity.java
```java
package com.example.myapp;

import android.os.*;
import android.util.Xml;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.net.URL;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        ListView list = new ListView(this);
        list.setPadding(30, 150, 30, 30);
        setContentView(list);

        new Thread(() -> {
            try {
                ArrayList<String> titles = new ArrayList<>();
                XmlPullParser x = Xml.newPullParser();
                x.setInput(new URL("https://feeds.bbci.co.uk/news/rss.xml").openStream(), null);
                while (x.next() != XmlPullParser.END_DOCUMENT) {
                    if ("title".equals(x.getName()) && x.getEventType() == XmlPullParser.START_TAG) {
                        titles.add(x.nextText());
                    }
                }
                runOnUiThread(() -> list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titles)));
            } catch (Exception e) { }
        }).start();
    }
}
```

## Output

**Titles read from the RSS feed**

<img src="output1.png" width="300">

## Troubleshooting
- **Screen stays empty**: No internet, or the INTERNET permission line is missing from AndroidManifest.xml. Check both and run again.
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
