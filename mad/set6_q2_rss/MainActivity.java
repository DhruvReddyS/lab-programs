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
