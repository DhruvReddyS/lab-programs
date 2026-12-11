package com.example.myapp;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText num1, num2;
    TextView result;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        num2 = findViewById(R.id.num2);
        result = findViewById(R.id.result);

        findViewById(R.id.add).setOnClickListener(v -> calculate('+'));
        findViewById(R.id.sub).setOnClickListener(v -> calculate('-'));
        findViewById(R.id.mul).setOnClickListener(v -> calculate('*'));
        findViewById(R.id.div).setOnClickListener(v -> calculate('/'));
    }

    void calculate(char op) {
        double a = Double.parseDouble(num1.getText().toString());
        double b = Double.parseDouble(num2.getText().toString());
        double ans = 0;
        if (op == '+') ans = a + b;
        if (op == '-') ans = a - b;
        if (op == '*') ans = a * b;
        if (op == '/') ans = a / b;
        result.setText("Result: " + ans);
    }
}
