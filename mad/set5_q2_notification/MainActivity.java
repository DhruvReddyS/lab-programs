package com.example.myapp;

import android.app.*;
import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText msg = new EditText(this);
        msg.setHint("Message");
        Button show = new Button(this);
        show.setText("Show Notification");

        l.addView(msg);
        l.addView(show);
        setContentView(l);

        requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 1);
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26) {
            nm.createNotificationChannel(new NotificationChannel("ch1", "My Channel", NotificationManager.IMPORTANCE_HIGH));
        }

        show.setOnClickListener(v -> {
            Notification n = new NotificationCompat.Builder(this, "ch1")
                    .setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setContentTitle("New Notification")
                    .setContentText(msg.getText().toString())
                    .build();
            nm.notify(1, n);
        });
    }
}
