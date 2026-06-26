package com.example.noticonv2;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.location.LocationManager;

import com.example.noticonv2.LocationHelper;

public class LocationReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(
            Context context,
            Intent intent
    ) {

        if (LocationManager.PROVIDERS_CHANGED_ACTION
                .equals(intent.getAction())) {

            LocationHelper.updateLocation(context);
        }
    }
}