package com.example.noticonv2;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.provider.Settings;

import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.HashMap;
import java.util.Map;

public class LocationHelper {

    public static void updateLocation(Context context) {

        String deviceId =
                Settings.Secure.getString(
                        context.getContentResolver(),
                        Settings.Secure.ANDROID_ID
                );

        boolean isLocationOn = isLocationEnabled(context);

        DatabaseReference ref =
                FirebaseDatabase.getInstance()
                        .getReference("devices")
                        .child(deviceId);

        FusedLocationProviderClient fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(context);

        if (ActivityCompat.checkSelfPermission(
                context,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            return;
        }

        fusedLocationClient
                .getLastLocation()
                .addOnSuccessListener(location -> {

                    double lat = 0;
                    double lng = 0;

                    if (location != null) {
                        lat = location.getLatitude();
                        lng = location.getLongitude();
                    }

                    Map<String, Object> map = new HashMap<>();

                    map.put(
                            "locationStatus",
                            isLocationOn ? "on" : "off"
                    );

                    map.put("lastLatitude", lat);
                    map.put("lastLongitude", lng);

                    map.put(
                            "lastUpdate",
                            System.currentTimeMillis()
                    );

                    ref.updateChildren(map);
                });
    }

    private static boolean isLocationEnabled(Context context) {

        LocationManager lm =
                (LocationManager) context.getSystemService(
                        Context.LOCATION_SERVICE
                );

        return lm.isProviderEnabled(LocationManager.GPS_PROVIDER)
                || lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER);
    }
}