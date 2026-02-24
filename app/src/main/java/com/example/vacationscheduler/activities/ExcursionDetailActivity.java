package com.example.vacationscheduler;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;
import com.example.vacationscheduler.database.VacationDatabase;
import com.example.vacationscheduler.entities.Excursion;
import com.example.vacationscheduler.utils.DateUtils;
import com.example.vacationscheduler.utils.NotificationUtils;

public class ExcursionDetailActivity extends AppCompatActivity {
    private EditText etTitle, etDate;
    private Button btnSave, btnDelete, btnSetAlert;

    private VacationDatabase database;
    private Excursion excursion;
    private int excursionId = -1;
    private int vacationId;
    private String vacationStartDate;
    private String vacationEndDate;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_excursion_detail);

        database = VacationDatabase.getInstance(this);

        excursionId = getIntent().getIntExtra("excursion_id", -1);
        vacationId = getIntent().getIntExtra("vacation_id", -1);
        vacationStartDate = getIntent().getStringExtra("vacation_start_date");
        vacationEndDate = getIntent().getStringExtra("vacation_end_date");

        initViews();
        loadExcursion();
    }

    private void initViews() {
        etTitle = findViewById(R.id.et_excursion_title);
        etDate = findViewById(R.id.et_excursion_date);
        btnSave = findViewById(R.id.btn_save_excursion);
        btnDelete = findViewById(R.id.btn_delete_excursion);
        btnSetAlert = findViewById(R.id.btn_set_excursion_alert);

        btnSave.setOnClickListener(v -> saveExcursion());
        btnDelete.setOnClickListener(v -> deleteExcursion());
        btnSetAlert.setOnClickListener(v -> setExcursionAlert());

        if (excursionId == -1) {
            btnDelete.setVisibility(View.GONE);
            btnSetAlert.setVisibility(View.GONE);
        }
    }

    private void loadExcursion() {
        if (excursionId != -1) {
            excursion = database.excursionDao().getExcursionById(excursionId);
            if (excursion != null) {
                etTitle.setText(excursion.getTitle());
                etDate.setText(excursion.getDate());
            }
        }
    }

    private void saveExcursion() {
        String title = etTitle.getText().toString().trim();
        String date = etDate.getText().toString().trim();

        if (title.isEmpty() || date.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!DateUtils.isValidDate(date)) {
            Toast.makeText(this, "Please enter valid date (MM/dd/yyyy)", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!DateUtils.isDateInRange(date, vacationStartDate, vacationEndDate)) {
            Toast.makeText(this, "Excursion date must be within vacation dates", Toast.LENGTH_SHORT).show();
            return;
        }

        if (excursion == null) {
            excursion = new Excursion(vacationId, title, date);
            database.excursionDao().insertExcursion(excursion);
        } else {
            excursion.setTitle(title);
            excursion.setDate(date);
            database.excursionDao().updateExcursion(excursion);
        }

        Toast.makeText(this, "Excursion saved successfully", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void deleteExcursion() {
        if (excursion != null) {
            new AlertDialog.Builder(this)
                    .setTitle("Delete Excursion")
                    .setMessage("Are you sure you want to delete this excursion?")
                    .setPositiveButton("Delete", (dialog, which) -> {
                        database.excursionDao().deleteExcursion(excursion);
                        Toast.makeText(this, "Excursion deleted", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        }
    }

    private void setExcursionAlert() {
        if (excursion != null) {
 
            showExcursionNotification();

 
            NotificationUtils.scheduleExcursionNotification(
                    this, excursion.getTitle(), excursion.getDate(),
                    excursion.getExcursionId() + 1000
            );

            Toast.makeText(this, "✓ Excursion Alert set and notification sent!", Toast.LENGTH_LONG).show();
        }
    }

    private void showExcursionNotification() {
        try {
            NotificationManager notificationManager = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                NotificationChannel channel = new NotificationChannel(
                        "vacation_notifications",
                        "Vacation Reminders",
                        NotificationManager.IMPORTANCE_HIGH
                );
                channel.setDescription("Notifications for vacation and excursion reminders");
                channel.enableVibration(true);
                channel.enableLights(true);
                notificationManager.createNotificationChannel(channel);
            }
            String notificationTitle = "Excursion Reminder";
            String notificationMessage = "Excursion: " + excursion.getTitle() + " is scheduled for today!";

            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, "vacation_notifications")
                    .setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setContentTitle(notificationTitle)
                    .setContentText(notificationMessage)
                    .setPriority(NotificationCompat.PRIORITY_MAX)
                    .setDefaults(NotificationCompat.DEFAULT_ALL)
                    .setAutoCancel(true)
                    .setVisibility(NotificationCompat.VISIBILITY_PUBLIC);
            notificationManager.notify(2001, builder.build());

            android.util.Log.d("ExcursionAlert", "Notification sent: " + notificationTitle + " - " + notificationMessage);

        } catch (Exception e) {
            android.util.Log.e("ExcursionAlert", "Notification failed", e);
            showExcursionAlertDialog();
        }
    }

    // 备用弹窗方法
    private void showExcursionAlertDialog() {
        new AlertDialog.Builder(this)
                .setTitle("Excursion Reminder")
                .setMessage("Excursion: " + excursion.getTitle() + " is scheduled for today!")
                .setIcon(android.R.drawable.ic_dialog_info)
                .setPositiveButton("OK", null)
                .show();
    }
}