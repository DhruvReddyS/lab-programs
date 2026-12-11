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

import android.os.Bundle;
import android.util.Xml;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.net.URL;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ListView list = new ListView(this);
        list.setPadding(30, 150, 30, 30);
        setContentView(list);

        ArrayList<String> titles = new ArrayList<>();

        new Thread(() -> {
            try {
                URL url = new URL("https://feeds.bbci.co.uk/news/rss.xml");
                XmlPullParser parser = Xml.newPullParser();
                parser.setInput(url.openStream(), null);

                while (parser.next() != XmlPullParser.END_DOCUMENT) {
                    if (parser.getEventType() == XmlPullParser.START_TAG && parser.getName().equals("title")) {
                        titles.add(parser.nextText());
                    }
                }

                runOnUiThread(() -> list.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, titles)));
            } catch (Exception e) {
                runOnUiThread(() -> Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_LONG).show());
            }
        }).start();
    }
}
```

## Output

**Titles read from the RSS feed**

<img src="output1.png" width="300">

## Troubleshooting
- **Error: Unable to resolve host**: No internet on the emulator or PC. Check the connection, or add the INTERNET permission line to AndroidManifest.xml.
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
