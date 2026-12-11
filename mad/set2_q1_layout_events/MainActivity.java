package com.example.myapp;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText name = new EditText(this);
        name.setHint("Name");
        Button submit = new Button(this);
        submit.setText("Submit");
        Button clear = new Button(this);
        clear.setText("Clear");
        TextView t = new TextView(this);
        t.setTextSize(24);

        LinearLayout row = new LinearLayout(this);
        row.addView(submit);
        row.addView(clear);

        l.addView(name);
        l.addView(row);
        l.addView(t);
        setContentView(l);

        submit.setOnClickListener(v -> {
            t.setText("Welcome " + name.getText());
            Toast.makeText(this, "Submit clicked", Toast.LENGTH_SHORT).show();
        });

        clear.setOnClickListener(v -> {
            name.setText("");
            t.setText("");
            Toast.makeText(this, "Clear clicked", Toast.LENGTH_SHORT).show();
        });
    }
}
