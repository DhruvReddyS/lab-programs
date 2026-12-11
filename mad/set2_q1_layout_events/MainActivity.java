package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText name = findViewById(R.id.name);
        Button submitBtn = findViewById(R.id.submitBtn);
        Button clearBtn = findViewById(R.id.clearBtn);
        TextView result = findViewById(R.id.result);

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
