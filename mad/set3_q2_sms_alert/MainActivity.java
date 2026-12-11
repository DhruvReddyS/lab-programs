package com.example.myapp;

import android.Manifest;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import android.view.Gravity;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    BroadcastReceiver receiver = new BroadcastReceiver() {
        public void onReceive(Context context, Intent intent) {
            SmsMessage[] msgs = Telephony.Sms.Intents.getMessagesFromIntent(intent);
            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("New Message")
                    .setMessage("From: " + msgs[0].getOriginatingAddress() + "\n\n" + msgs[0].getMessageBody())
                    .setPositiveButton("OK", null)
                    .show();
        }
    };

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        TextView text = new TextView(this);
        text.setText("Waiting for SMS...");
        text.setTextSize(22);
        text.setGravity(Gravity.CENTER);
        setContentView(text);

        requestPermissions(new String[]{Manifest.permission.RECEIVE_SMS}, 1);
        registerReceiver(receiver, new IntentFilter("android.provider.Telephony.SMS_RECEIVED"));
    }

    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(receiver);
    }
}
