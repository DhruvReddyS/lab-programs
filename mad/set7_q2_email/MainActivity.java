package com.example.myapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(50, 150, 50, 50);

        EditText to = new EditText(this);
        to.setHint("To");

        EditText subject = new EditText(this);
        subject.setHint("Subject");

        EditText message = new EditText(this);
        message.setHint("Message");

        Button sendBtn = new Button(this);
        sendBtn.setText("Send Email");

        layout.addView(to);
        layout.addView(subject);
        layout.addView(message);
        layout.addView(sendBtn);
        setContentView(layout);

        sendBtn.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SEND);
            intent.putExtra(Intent.EXTRA_EMAIL, new String[]{to.getText().toString()});
            intent.putExtra(Intent.EXTRA_SUBJECT, subject.getText().toString());
            intent.putExtra(Intent.EXTRA_TEXT, message.getText().toString());
            intent.setType("message/rfc822");
            startActivity(Intent.createChooser(intent, "Send Email"));
        });
    }
}
