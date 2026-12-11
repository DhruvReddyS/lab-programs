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
```

## Output

**Records inserted and viewed**

<img src="output1.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project. Red text on a class name: click it and press Alt+Enter to import it.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing permission line in AndroidManifest.xml or an empty number box.
