package com.example.myapp;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.*;
import java.util.Scanner;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText data = new EditText(this);
        data.setHint("Enter text");
        Button write = new Button(this);
        write.setText("Write");
        Button read = new Button(this);
        read.setText("Read");
        TextView t = new TextView(this);
        t.setTextSize(20);

        l.addView(data);
        l.addView(write);
        l.addView(read);
        l.addView(t);
        setContentView(l);

        File file = new File(getExternalFilesDir(null), "mydata.txt");

        write.setOnClickListener(v -> {
            try {
                FileWriter w = new FileWriter(file);
                w.write(data.getText().toString());
                w.close();
                Toast.makeText(this, "Saved to SD card", Toast.LENGTH_SHORT).show();
            } catch (Exception e) { }
        });

        read.setOnClickListener(v -> {
            try {
                Scanner s = new Scanner(file);
                t.setText("File: " + file + "\n\nData: " + s.nextLine());
            } catch (Exception e) { }
        });
    }
}
