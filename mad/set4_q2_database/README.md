# Develop an application that makes use of Database

**Aim:** A SQLite database stores student names and marks. Insert adds a record and View shows all records from the table.

## How to run in Android Studio

1. Open Android Studio → New Project → Empty Views Activity → Next.

2. Name: MyApp, Language: Java, Minimum SDK: API 24 → Finish. Wait until Gradle sync at the bottom finishes.
   - With the name MyApp the package is com.example.myapp, the same as the first line of the code below.

3. Open app → res → layout → activity_main.xml. Click Code at the top right, select all (Ctrl+A), delete, and paste activity_main.xml from below.

4. Open app → java → com.example.myapp → MainActivity.java. Select all (Ctrl+A), delete, and paste MainActivity.java from below.
   - If your project has another name, keep your own first line (package ...) and paste everything after it.

5. Start an emulator: Device Manager on the right → ▶ next to a phone. Then click the green Run ▶ button (Shift+F10).

6. Test it:
   - Enter a name and marks, tap Insert. Add two or three students.
   - Tap View to show all the records stored in the database.

## Code

### activity_main.xml
```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:layout_margin="20dp"
    android:fitsSystemWindows="true">

    <EditText
        android:id="@+id/name"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Student name" />

    <EditText
        android:id="@+id/marks"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:hint="Marks"
        android:inputType="number" />

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:orientation="horizontal">

        <Button
            android:id="@+id/insertBtn"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Insert" />

        <Button
            android:id="@+id/viewBtn"
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="View" />
    </LinearLayout>

    <TextView
        android:id="@+id/result"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="20dp"
        android:textSize="20sp" />
</LinearLayout>
```

### MainActivity.java
```java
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
```

## Output

**Records inserted and viewed**

<img src="output1.png" width="300">

## Troubleshooting
- **Cannot resolve symbol R (red text)**: Wait for Gradle sync to finish, or click File → Sync Project with Gradle Files. Check that the first line package matches your project.
- **App keeps stopping**: Open Logcat at the bottom of Android Studio and read the red line. Usually a missing line in AndroidManifest.xml or an id in Java that is not in activity_main.xml.
