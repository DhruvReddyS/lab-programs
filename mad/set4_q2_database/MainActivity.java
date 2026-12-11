package com.example.myapp;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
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
        EditText marks = new EditText(this);
        marks.setHint("Marks");
        Button insert = new Button(this);
        insert.setText("Insert");
        Button view = new Button(this);
        view.setText("View");
        TextView t = new TextView(this);
        t.setTextSize(20);

        l.addView(name);
        l.addView(marks);
        l.addView(insert);
        l.addView(view);
        l.addView(t);
        setContentView(l);

        SQLiteDatabase db = openOrCreateDatabase("StudentDB", MODE_PRIVATE, null);
        db.execSQL("CREATE TABLE IF NOT EXISTS student(name TEXT, marks INTEGER)");

        insert.setOnClickListener(v -> {
            db.execSQL("INSERT INTO student VALUES('" + name.getText() + "', " + marks.getText() + ")");
            Toast.makeText(this, "Inserted", Toast.LENGTH_SHORT).show();
            name.setText("");
            marks.setText("");
        });

        view.setOnClickListener(v -> {
            Cursor c = db.rawQuery("SELECT * FROM student", null);
            String s = "Name - Marks\n";
            while (c.moveToNext()) {
                s = s + c.getString(0) + " - " + c.getInt(1) + "\n";
            }
            t.setText(s);
        });
    }
}
