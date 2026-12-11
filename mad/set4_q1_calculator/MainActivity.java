package com.example.myapp;

import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText n1 = new EditText(this);
        n1.setHint("First number");
        EditText n2 = new EditText(this);
        n2.setHint("Second number");
        TextView t = new TextView(this);
        t.setTextSize(24);

        LinearLayout row = new LinearLayout(this);
        String[] ops = {"+", "-", "*", "/"};
        for (String op : ops) {
            Button btn = new Button(this);
            btn.setText(op);
            row.addView(btn);
            btn.setOnClickListener(v -> {
                double x = Double.parseDouble(n1.getText().toString());
                double y = Double.parseDouble(n2.getText().toString());
                double ans = 0;
                if (op.equals("+")) ans = x + y;
                if (op.equals("-")) ans = x - y;
                if (op.equals("*")) ans = x * y;
                if (op.equals("/")) ans = x / y;
                t.setText("Result: " + ans);
            });
        }

        l.addView(n1);
        l.addView(n2);
        l.addView(row);
        l.addView(t);
        setContentView(l);
    }
}
