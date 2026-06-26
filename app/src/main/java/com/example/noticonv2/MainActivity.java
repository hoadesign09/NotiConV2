package com.example.noticonv2;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_CODE = 1001;

    private TextView txtDevice;
    private Button btnNotificationPermission;
    private Button btnRefreshLocation;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        initViews();
        setupDeviceInfo();
        setupEvents();

        checkLocationPermission();

        if (hasLocationPermission()) {
            LocationHelper.updateLocation(this);
        }
    }

    private void initViews() {
        txtDevice = findViewById(R.id.txtDevice);
        btnNotificationPermission = findViewById(R.id.btnNotificationPermission);
        btnRefreshLocation = findViewById(R.id.btnRefreshLocation);
    }

    private void setupDeviceInfo() {
        String deviceId = Settings.Secure.getString(
                getContentResolver(),
                Settings.Secure.ANDROID_ID
        );

        txtDevice.setText("Device ID: " + deviceId);
    }

    private void setupEvents() {

        btnNotificationPermission.setOnClickListener(v ->
                startActivity(
                        new Intent(
                                "android.settings.ACTION_NOTIFICATION_LISTENER_SETTINGS"
                        )
                )
        );

        btnRefreshLocation.setOnClickListener(v -> {

            if (hasLocationPermission()) {
                LocationHelper.updateLocation(this);
            } else {
                checkLocationPermission();
            }

        });
    }

    private boolean hasLocationPermission() {

        return ContextCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED;
    }

    private void checkLocationPermission() {

        if (!hasLocationPermission()) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATION_PERMISSION_CODE
            );
        }
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            String[] permissions,
            int[] grantResults
    ) {
        super.onRequestPermissionsResult(
                requestCode,
                permissions,
                grantResults
        );

        if (requestCode == LOCATION_PERMISSION_CODE) {

            if (grantResults.length > 0
                    && grantResults[0] == PackageManager.PERMISSION_GRANTED) {

                LocationHelper.updateLocation(this);
            }
        }
    }
}