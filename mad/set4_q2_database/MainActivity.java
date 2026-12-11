package com.example.myapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        EditText name = findViewById(R.id.name);
        EditText marks = findViewById(R.id.marks);
        TextView result = findViewById(R.id.result);

        SQLiteDatabase db = openOrCreateDatabase("StudentDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS student(name TEXT, marks INTEGER)");

        findViewById(R.id.insertBtn).setOnClickListener(v -> {
            db.execSQL("INSERT INTO student VALUES(?, ?)",
                    new Object[]{name.getText().toString(), marks.getText().toString()});
            Toast.makeText(this, "Record inserted", Toast.LENGTH_SHORT).show();
            name.setText("");
            marks.setText("");
        });

        findViewById(R.id.viewBtn).setOnClickListener(v -> {
            Cursor c = db.rawQuery("SELECT * FROM student", null);
            String data = "Name - Marks\n";
            while (c.moveToNext()) {
                data = data + c.getString(0) + " - " + c.getInt(1) + "\n";
            }
            c.close();
            result.setText(data);
        });
    }
}
