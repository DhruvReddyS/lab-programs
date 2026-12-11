package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        EditText name = new EditText(this);
        name.setHint("Enter your name");

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);

        Button submitBtn = new Button(this);
        submitBtn.setText("Submit");

        Button clearBtn = new Button(this);
        clearBtn.setText("Clear");

        TextView result = new TextView(this);
        result.setTextSize(22);

        row.addView(submitBtn);
        row.addView(clearBtn);
        layout.addView(name);
        layout.addView(row);
        layout.addView(result);
        setContentView(layout);

        submitBtn.setOnClickListener(v -> {
            result.setText("Welcome " + name.getText().toString());
            Toast.makeText(this, "Submit clicked", Toast.LENGTH_SHORT).show();
        });

        clearBtn.setOnClickListener(v -> {
            name.setText("");
            result.setText("");
            Toast.makeText(this, "Clear clicked", Toast.LENGTH_SHORT).show();
        });
    }
}
