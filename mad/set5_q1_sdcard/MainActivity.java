package com.example.myapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        EditText data = new EditText(this);
        data.setHint("Enter text to save");

        Button writeBtn = new Button(this);
        writeBtn.setText("Write");

        Button readBtn = new Button(this);
        readBtn.setText("Read");

        TextView result = new TextView(this);
        result.setTextSize(18);

        layout.addView(data);
        layout.addView(writeBtn);
        layout.addView(readBtn);
        layout.addView(result);
        setContentView(layout);

        File file = new File(getExternalFilesDir(null), "mydata.txt");

        writeBtn.setOnClickListener(v -> {
            try {
                FileOutputStream fos = new FileOutputStream(file);
                fos.write(data.getText().toString().getBytes());
                fos.close();
                Toast.makeText(this, "Saved to SD card", Toast.LENGTH_SHORT).show();
                data.setText("");
            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        readBtn.setOnClickListener(v -> {
            try {
                BufferedReader br = new BufferedReader(new FileReader(file));
                result.setText("File: " + file.getPath() + "\n\nData: " + br.readLine());
                br.close();
            } catch (Exception e) {
                Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
