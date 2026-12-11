package com.example.myapp;

import android.app.*;
import android.content.*;
import android.media.RingtoneManager;
import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Calendar;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setPadding(50, 150, 50, 50);

        EditText hour = new EditText(this);
        hour.setHint("Hour (0-23)");
        EditText min = new EditText(this);
        min.setHint("Minute");
        Button set = new Button(this);
        set.setText("Set Alarm");

        l.addView(hour);
        l.addView(min);
        l.addView(set);
        setContentView(l);

        set.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            cal.set(Calendar.HOUR_OF_DAY, Integer.parseInt(hour.getText().toString()));
            cal.set(Calendar.MINUTE, Integer.parseInt(min.getText().toString()));
            cal.set(Calendar.SECOND, 0);

            PendingIntent pi = PendingIntent.getBroadcast(this, 0, new Intent(this, Alarm.class), PendingIntent.FLAG_IMMUTABLE);
            AlarmManager am = (AlarmManager) getSystemService(ALARM_SERVICE);
            am.setExact(AlarmManager.RTC_WAKEUP, cal.getTimeInMillis(), pi);
            Toast.makeText(this, "Alarm set", Toast.LENGTH_SHORT).show();
        });
    }

    public static class Alarm extends BroadcastReceiver {
        public void onReceive(Context c, Intent i) {
            Toast.makeText(c, "Wake up! Alarm ringing", Toast.LENGTH_LONG).show();
            RingtoneManager.getRingtone(c, RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM)).play();
        }
    }
}
