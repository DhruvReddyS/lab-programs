# Develop an application that makes use of Database

**Aim:** A SQLite database stores student names and marks. Insert adds a record and View shows all records from the table.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - The whole screen is made in Java, so there is no XML to type. Do not touch activity_main.xml.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

4. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

5. Test it:
   - Enter a name and marks, tap Insert. Add two or three students.
   - Tap View to show all the records stored in the database.

## Code

### MainActivity.java
```java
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
```

## Output

**Records inserted and viewed**

<img src="output1.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
