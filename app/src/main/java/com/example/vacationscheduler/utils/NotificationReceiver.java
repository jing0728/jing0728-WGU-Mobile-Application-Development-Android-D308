package com.example.vacationscheduler.utils;

import android.app.NotificationManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.example.vacationscheduler.R;

public class NotificationReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        String title = intent.getStringExtra("title");
        String message = intent.getStringExtra("message");
        int notificationId = intent.getIntExtra("notificationId", 0);

        NotificationCompat.Builder builder = new NotificationCompat.Builder(context, "vacation_notifications")
                .setSmallIcon(android.R.drawable.ic_dialog_info) 
                .setContentTitle(title != null ? title : "Vacation Reminder")
                .setContentText(message != null ? message : "You have a vacation reminder")
                .setPriority(NotificationCompat.PRIORITY_HIGH) 
                .setAutoCancel(true)
                .setDefaults(NotificationCompat.DEFAULT_ALL) 
                .setVisibility(NotificationCompat.VISIBILITY_PUBLIC); 

        NotificationManager notificationManager = (NotificationManager) context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (notificationManager != null) {
            notificationManager.notify(notificationId, builder.build());
        }
    }
}