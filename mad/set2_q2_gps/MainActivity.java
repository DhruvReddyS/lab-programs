package com.example.myapp;

import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.*;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView t;

    protected void onCreate(Bundle b) {
        super.onCreate(b);
        t = new TextView(this);
        t.setText("Waiting for location...");
        t.setTextSize(24);
        t.setPadding(50, 150, 50, 50);
        setContentView(t);
        requestPermissions(new String[]{"android.permission.ACCESS_FINE_LOCATION"}, 1);
    }

    public void onRequestPermissionsResult(int code, String[] p, int[] r) {
        super.onRequestPermissionsResult(code, p, r);
        if (checkSelfPermission("android.permission.ACCESS_FINE_LOCATION") == PackageManager.PERMISSION_GRANTED) {
            LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
            lm.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000, 0, loc ->
                    t.setText("Latitude: " + loc.getLatitude() + "\nLongitude: " + loc.getLongitude()));
        }
    }
}
