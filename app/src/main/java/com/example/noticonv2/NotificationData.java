package com.example.noticonv2;

public class NotificationData {

    public String packageName;
    public String appName;
    public String title;
    public String content;
    public long timestamp;

    public NotificationData() {
    }

    public NotificationData(
            String packageName,
            String appName,
            String title,
            String content,
            long timestamp
    ) {
        this.packageName = packageName;
        this.appName = appName;
        this.title = title;
        this.content = content;
        this.timestamp = timestamp;
    }
}