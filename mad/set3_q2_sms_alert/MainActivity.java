package com.example.myapp;

import android.app.AlertDialog;
import android.content.*;
import android.os.*;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        TextView t = new TextView(this);
        t.setText("Waiting for SMS...");
        t.setTextSize(24);
        t.setPadding(50, 150, 50, 50);
        setContentView(t);
        requestPermissions(new String[]{"android.permission.RECEIVE_SMS"}, 1);

        registerReceiver(new BroadcastReceiver() {
            public void onReceive(Context c, Intent i) {
                SmsMessage sms = Telephony.Sms.Intents.getMessagesFromIntent(i)[0];
                new AlertDialog.Builder(MainActivity.this)
                        .setTitle("New Message")
                        .setMessage("From: " + sms.getOriginatingAddress() + "\n" + sms.getMessageBody())
                        .setPositiveButton("OK", null)
                        .show();
            }
        }, new IntentFilter("android.provider.Telephony.SMS_RECEIVED"));
    }
}
