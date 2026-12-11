package com.example.myapp;

import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    TextView result;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        num1 = new EditText(this);
        num1.setHint("Enter first number");
        num1.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

        num2 = new EditText(this);
        num2.setHint("Enter second number");
        num2.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);

        LinearLayout row = new LinearLayout(this);
        String[] ops = {"+", "-", "*", "/"};
        for (String op : ops) {
            Button b = new Button(this);
            b.setText(op);
            b.setOnClickListener(v -> calculate(op));
            row.addView(b);
        }

        result = new TextView(this);
        result.setText("Result: ");
        result.setTextSize(24);

        layout.addView(num1);
        layout.addView(num2);
        layout.addView(row);
        layout.addView(result);
        setContentView(layout);
    }

    void calculate(String op) {
        double a = Double.parseDouble(num1.getText().toString());
        double b = Double.parseDouble(num2.getText().toString());
        double ans = 0;
        if (op.equals("+")) ans = a + b;
        if (op.equals("-")) ans = a - b;
        if (op.equals("*")) ans = a * b;
        if (op.equals("/")) ans = a / b;
        result.setText("Result: " + ans);
    }
}
