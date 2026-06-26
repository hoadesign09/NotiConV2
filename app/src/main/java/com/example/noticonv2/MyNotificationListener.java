package com.example.noticonv2;

import android.app.Notification;
import android.provider.Settings;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

import com.example.noticonv2.NotificationData;
import com.google.firebase.database.FirebaseDatabase;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class MyNotificationListener
        extends NotificationListenerService {

    private static String lastKey = "";

    @Override
    public void onNotificationPosted(
            StatusBarNotification sbn
    ) {

        String packageName = sbn.getPackageName();

        if (!isSupportedApp(packageName)) {
            return;
        }

        Notification notification =
                sbn.getNotification();

        CharSequence title =
                notification.extras.getCharSequence(
                        Notification.EXTRA_TITLE
                );

        CharSequence text =
                notification.extras.getCharSequence(
                        Notification.EXTRA_TEXT
                );

        String titleText =
                title != null
                        ? title.toString()
                        : "";

        String contentText =
                text != null
                        ? text.toString()
                        : "";

        String key =
                packageName +
                        titleText +
                        contentText;

        if (key.equals(lastKey)) {
            return;
        }

        lastKey = key;

        String deviceId =
                Settings.Secure.getString(
                        getContentResolver(),
                        Settings.Secure.ANDROID_ID
                );

        String date =
                new SimpleDateFormat(
                        "yyyy-MM-dd",
                        Locale.getDefault()
                ).format(new Date());

        NotificationData data =
                new NotificationData(
                        packageName,
                        getAppName(packageName),
                        titleText,
                        contentText,
                        System.currentTimeMillis()
                );

        FirebaseDatabase
                .getInstance()
                .getReference("notifications")
                .child(deviceId)
                .child(date)
                .child(getAppKey(packageName))
                .push()
                .setValue(data);
    }

    private boolean isSupportedApp(
            String packageName
    ) {

        switch (packageName) {

            case "com.zing.zalo":
            case "com.facebook.katana":
            case "com.facebook.orca":
            case "com.instagram.android":
            case "com.instagram.barcelona":
            case "com.ss.android.ugc.trill":
            case "com.locket.Locket":
            case "com.google.android.apps.messaging":
            case "com.samsung.android.messaging":
                return true;

            default:
                return false;
        }
    }

    private String getAppKey(
            String packageName
    ) {

        switch (packageName) {

            case "com.zing.zalo":
                return "zalo";

            case "com.facebook.orca":
                return "messenger";

            case "com.facebook.katana":
                return "facebook";

            case "com.instagram.android":
                return "instagram";

            case "com.instagram.barcelona":
                return "threads";

            case "com.ss.android.ugc.trill":
                return "tiktok";

            case "com.locket.Locket":
                return "locket";

            case "com.google.android.apps.messaging":
            case "com.samsung.android.messaging":
                return "sms";

            default:
                return "other";
        }
    }

    private String getAppName(
            String packageName
    ) {

        switch (packageName) {

            case "com.zing.zalo":
                return "Zalo";

            case "com.facebook.orca":
                return "Messenger";

            case "com.facebook.katana":
                return "Facebook";

            case "com.instagram.android":
                return "Instagram";

            case "com.instagram.barcelona":
                return "Threads";

            case "com.ss.android.ugc.trill":
                return "TikTok";

            case "com.locket.Locket":
                return "Locket";

            case "com.google.android.apps.messaging":
            case "com.samsung.android.messaging":
                return "SMS";

            default:
                return packageName;
        }
    }
}