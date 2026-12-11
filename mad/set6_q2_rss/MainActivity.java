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
