package com.example.myapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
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
        name.setHint("Student name");

        EditText marks = new EditText(this);
        marks.setHint("Marks");

        Button insertBtn = new Button(this);
        insertBtn.setText("Insert");

        Button viewBtn = new Button(this);
        viewBtn.setText("View");

        TextView result = new TextView(this);
        result.setTextSize(20);

        layout.addView(name);
        layout.addView(marks);
        layout.addView(insertBtn);
        layout.addView(viewBtn);
        layout.addView(result);
        setContentView(layout);

        SQLiteDatabase db = openOrCreateDatabase("StudentDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS student(name TEXT, marks INTEGER)");

        insertBtn.setOnClickListener(v -> {
            db.execSQL("INSERT INTO student VALUES(?, ?)",
                    new Object[]{name.getText().toString(), marks.getText().toString()});
            Toast.makeText(this, "Record inserted", Toast.LENGTH_SHORT).show();
            name.setText("");
            marks.setText("");
        });

        viewBtn.setOnClickListener(v -> {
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
