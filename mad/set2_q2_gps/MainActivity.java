package com.example.myapp;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    TextView text;

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        text = new TextView(this);
        text.setText("Waiting for location...");
        text.setTextSize(22);
        text.setGravity(Gravity.CENTER);
        setContentView(text);

        requestPermissions(new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 1);
        getLocation();
    }

    public void onRequestPermissionsResult(int code, String[] permissions, int[] results) {
        super.onRequestPermissionsResult(code, permissions, results);
        getLocation();
    }

    void getLocation() {
        if (checkSelfPermission(Manifest.permission.ACCESS_FINE_LOCATION) == PackageManager.PERMISSION_GRANTED) {
            LocationManager lm = (LocationManager) getSystemService(LOCATION_SERVICE);
            lm.requestLocationUpdates(LocationManager.GPS_PROVIDER, 1000, 1, location ->
                    text.setText("Latitude: " + location.getLatitude() + "\nLongitude: " + location.getLongitude()));
        }
    }
}
