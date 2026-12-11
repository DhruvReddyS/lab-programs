package com.example.myapp;

import android.os.Bundle;
import android.widget.EditText;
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
        setContentView(R.layout.activity_main);

        EditText data = findViewById(R.id.data);
        TextView result = findViewById(R.id.result);
        File file = new File(getExternalFilesDir(null), "mydata.txt");

        findViewById(R.id.writeBtn).setOnClickListener(v -> {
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

        findViewById(R.id.readBtn).setOnClickListener(v -> {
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
