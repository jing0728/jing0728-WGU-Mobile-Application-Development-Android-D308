package com.example.vacationscheduler;

import android.app.AlarmManager;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vacationscheduler.R;
import com.example.vacationscheduler.adapters.ExcursionAdapter;
import com.example.vacationscheduler.database.VacationDatabase;
import com.example.vacationscheduler.entities.Excursion;
import com.example.vacationscheduler.entities.Vacation;
import com.example.vacationscheduler.utils.DateUtils;
import com.example.vacationscheduler.utils.NotificationReceiver;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class VacationDetailActivity extends AppCompatActivity implements ExcursionAdapter.OnExcursionClickListener {
    private static final int NOTIFICATION_PERMISSION_CODE = 100;
    private static final String CHANNEL_ID = "vacation_notifications";

    private EditText etTitle, etHotel, etStartDate, etEndDate;
    private Button btnSave, btnDelete, btnSetStartAlert, btnSetEndAlert, btnShare;
    private RecyclerView recyclerViewExcursions;
    private FloatingActionButton fabAddExcursion;

    private VacationDatabase database;
    private Vacation vacation;
    private int vacationId = -1;
    private ExcursionAdapter excursionAdapter;
    private List<Excursion> excursions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_detail);

        database = VacationDatabase.getInstance(this);
        vacationId = getIntent().getIntExtra("vacation_id", -1);

        // 创建通知渠道
        createNotificationChannel();

        // 请求通知权限（Android 13+）
        checkNotificationPermission();

        initViews();
        loadVacation();
        loadExcursions();
    }

    private void checkNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this,
                    android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                ActivityCompat.requestPermissions(this,
                        new String[]{android.Manifest.permission.POST_NOTIFICATIONS},
                        NOTIFICATION_PERMISSION_CODE);
            }
        }
    }

    private void createNotificationChannel() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            CharSequence name = "Vacation Reminders";
            String description = "Notifications for vacation and excursion reminders";
            int importance = NotificationManager.IMPORTANCE_HIGH;

            NotificationChannel channel = new NotificationChannel(CHANNEL_ID, name, importance);
            channel.setDescription(description);
            channel.enableLights(true);
            channel.enableVibration(true);

            NotificationManager notificationManager = getSystemService(NotificationManager.class);
            if (notificationManager != null) {
                notificationManager.createNotificationChannel(channel);
            }
        }
    }

    private void initViews() {
        etTitle = findViewById(R.id.et_vacation_title);
        etHotel = findViewById(R.id.et_vacation_hotel);
        etStartDate = findViewById(R.id.et_vacation_start_date);
        etEndDate = findViewById(R.id.et_vacation_end_date);
        btnSave = findViewById(R.id.btn_save_vacation);
        btnDelete = findViewById(R.id.btn_delete_vacation);
        btnSetStartAlert = findViewById(R.id.btn_set_start_alert);
        btnSetEndAlert = findViewById(R.id.btn_set_end_alert);
        btnShare = findViewById(R.id.btn_share_vacation);
        recyclerViewExcursions = findViewById(R.id.recycler_view_excursions);
        fabAddExcursion = findViewById(R.id.fab_add_excursion);

        recyclerViewExcursions.setLayoutManager(new LinearLayoutManager(this));

        btnSave.setOnClickListener(v -> saveVacation());
        btnDelete.setOnClickListener(v -> deleteVacation());
        btnSetStartAlert.setOnClickListener(v -> setStartAlert());
        btnSetEndAlert.setOnClickListener(v -> setEndAlert());
        btnShare.setOnClickListener(v -> shareVacation());
        fabAddExcursion.setOnClickListener(v -> addExcursion());

        if (vacationId == -1) {
            btnDelete.setVisibility(View.GONE);
            btnSetStartAlert.setVisibility(View.GONE);
            btnSetEndAlert.setVisibility(View.GONE);
            btnShare.setVisibility(View.GONE);
            fabAddExcursion.setVisibility(View.GONE);
        }
    }

    private void loadVacation() {
        if (vacationId != -1) {
            vacation = database.vacationDao().getVacationById(vacationId);
            if (vacation != null) {
                etTitle.setText(vacation.getTitle());
                etHotel.setText(vacation.getHotel());
                etStartDate.setText(vacation.getStartDate());
                etEndDate.setText(vacation.getEndDate());
            }
        }
    }

    private void loadExcursions() {
        if (vacationId != -1) {
            excursions = database.excursionDao().getExcursionsForVacation(vacationId);
            excursionAdapter = new ExcursionAdapter(excursions, this);
            recyclerViewExcursions.setAdapter(excursionAdapter);
        }
    }

    private void saveVacation() {
        String title = etTitle.getText().toString().trim();
        String hotel = etHotel.getText().toString().trim();
        String startDate = etStartDate.getText().toString().trim();
        String endDate = etEndDate.getText().toString().trim();

        if (title.isEmpty() || hotel.isEmpty() || startDate.isEmpty() || endDate.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!DateUtils.isValidDate(startDate)) {
            Toast.makeText(this, "Please enter valid start date (MM/dd/yyyy)", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!DateUtils.isValidDate(endDate)) {
            Toast.makeText(this, "Please enter valid end date (MM/dd/yyyy)", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!DateUtils.isEndDateAfterStartDate(startDate, endDate)) {
            Toast.makeText(this, "End date must be after start date", Toast.LENGTH_SHORT).show();
            return;
        }

        if (vacation == null) {
            vacation = new Vacation(title, hotel, startDate, endDate);
            database.vacationDao().insertVacation(vacation);
        } else {
            vacation.setTitle(title);
            vacation.setHotel(hotel);
            vacation.setStartDate(startDate);
            vacation.setEndDate(endDate);
            database.vacationDao().updateVacation(vacation);
        }

        Toast.makeText(this, "Vacation saved successfully", Toast.LENGTH_SHORT).show();
        finish();
    }

    private void deleteVacation() {
        if (vacation != null) {
            int excursionCount = database.vacationDao().getExcursionCountForVacation(vacation.getVacationId());
            if (excursionCount > 0) {
                Toast.makeText(this, "Cannot delete vacation with associated excursions", Toast.LENGTH_LONG).show();
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Delete Vacation")
                    .setMessage("Are you sure you want to delete this vacation?")
                    .setPositiveButton("Delete", (dialog, which) -> {
                        database.vacationDao().deleteVacation(vacation);
                        Toast.makeText(this, "Vacation deleted", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        }
    }


    private void setStartAlert() {
        if (vacation != null) {

            showImmediateNotification("START", vacation.getTitle(), vacation.getStartDate());

            scheduleNotification(vacation.getTitle(), vacation.getStartDate(), true);


            String message = String.format("✓ START Alert Set!\n" +
                    "• Immediate notification shown\n" +
                    "• Scheduled for: %s", vacation.getStartDate());

            Toast.makeText(this, message, Toast.LENGTH_LONG).show();


            android.util.Log.d("VacationAlert", "START alert set for: " + vacation.getTitle() +
                    " on " + vacation.getStartDate());
        }
    }

    private void setEndAlert() {
        if (vacation != null) {
            showImmediateNotification("END", vacation.getTitle(), vacation.getEndDate());

            scheduleNotification(vacation.getTitle(), vacation.getEndDate(), false);

            String message = String.format("✓ END Alert Set!\n" +
                    "• Immediate notification shown\n" +
                    "• Scheduled for: %s", vacation.getEndDate());

            Toast.makeText(this, message, Toast.LENGTH_LONG).show();

            android.util.Log.d("VacationAlert", "END alert set for: " + vacation.getTitle() +
                    " on " + vacation.getEndDate());
        }
    }


    private void showImmediateNotification(String type, String vacationTitle, String date) {
        try {
            NotificationManager notificationManager =
                    (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);

            String notificationTitle;
            String notificationText;
            int notificationId;

            if (type.equals("START")) {
                notificationTitle = "Vacation Starting!";
                notificationText = vacationTitle + " is starting today!";
                notificationId = 5001;
            } else {
                notificationTitle = "Vacation Ending!";
                notificationText = vacationTitle + " is ending today!";
                notificationId = 5002;
            }

            NotificationCompat.Builder builder = new NotificationCompat.Builder(this, CHANNEL_ID)
                    .setSmallIcon(android.R.drawable.ic_dialog_info)
                    .setContentTitle(notificationTitle)
                    .setContentText(notificationText)
                    .setStyle(new NotificationCompat.BigTextStyle()
                            .bigText(notificationText + "\nDate: " + date))
                    .setPriority(NotificationCompat.PRIORITY_MAX)
                    .setDefaults(NotificationCompat.DEFAULT_ALL)
                    .setAutoCancel(true)
                    .setVisibility(NotificationCompat.VISIBILITY_PUBLIC);

            notificationManager.notify(notificationId, builder.build());


            android.util.Log.d("VacationAlert",
                    String.format("Immediate %s notification shown: %s", type, notificationText));

        } catch (Exception e) {
            android.util.Log.e("VacationAlert", "Failed to show notification", e);

            showAlertDialog(type, vacationTitle);
        }
    }

    private void scheduleNotification(String vacationTitle, String dateStr, boolean isStart) {
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("MM/dd/yyyy", Locale.US);
            Date date = sdf.parse(dateStr);

            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            calendar.set(Calendar.HOUR_OF_DAY, 8); // 早上8点
            calendar.set(Calendar.MINUTE, 0);
            calendar.set(Calendar.SECOND, 0);

            Intent intent = new Intent(this, NotificationReceiver.class);
            intent.putExtra("title", isStart ? "Vacation Starting!" : "Vacation Ending!");
            intent.putExtra("message", vacationTitle + " is " +
                    (isStart ? "starting" : "ending") + " today!");
            intent.putExtra("notificationId", isStart ? 6001 : 6002);

            PendingIntent pendingIntent = PendingIntent.getBroadcast(
                    this,
                    isStart ? 6001 : 6002,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE
            );

            AlarmManager alarmManager = (AlarmManager) getSystemService(Context.ALARM_SERVICE);
            if (alarmManager != null) {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                    alarmManager.setExactAndAllowWhileIdle(
                            AlarmManager.RTC_WAKEUP,
                            calendar.getTimeInMillis(),
                            pendingIntent
                    );
                } else {
                    alarmManager.setExact(
                            AlarmManager.RTC_WAKEUP,
                            calendar.getTimeInMillis(),
                            pendingIntent
                    );
                }

                android.util.Log.d("VacationAlert",
                        String.format("Scheduled %s notification for: %s",
                                isStart ? "START" : "END", dateStr));
            }
        } catch (Exception e) {
            android.util.Log.e("VacationAlert", "Failed to schedule notification", e);
        }
    }

    // 备用方案：显示对话框
    private void showAlertDialog(String type, String vacationTitle) {
        String title = type.equals("START") ? "Vacation Starting!" : "Vacation Ending!";
        String message = vacationTitle + " is " +
                (type.equals("START") ? "starting" : "ending") + " today!";

        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setIcon(android.R.drawable.ic_dialog_info)
                .setPositiveButton("OK", null)
                .show();
    }

    private void shareVacation() {
        if (vacation != null) {
            String shareText = "Vacation Details:\n" +
                    "Title: " + vacation.getTitle() + "\n" +
                    "Hotel: " + vacation.getHotel() + "\n" +
                    "Start Date: " + vacation.getStartDate() + "\n" +
                    "End Date: " + vacation.getEndDate();

            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT, shareText);
            startActivity(Intent.createChooser(shareIntent, "Share Vacation Details"));
        }
    }

    private void addExcursion() {
        if (vacation != null) {
            Intent intent = new Intent(this, ExcursionDetailActivity.class);
            intent.putExtra("vacation_id", vacation.getVacationId());
            intent.putExtra("vacation_start_date", vacation.getStartDate());
            intent.putExtra("vacation_end_date", vacation.getEndDate());
            startActivity(intent);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadExcursions();
    }

    @Override
    public void onExcursionClick(Excursion excursion) {
        Intent intent = new Intent(this, ExcursionDetailActivity.class);
        intent.putExtra("excursion_id", excursion.getExcursionId());
        intent.putExtra("vacation_id", excursion.getVacationId());
        intent.putExtra("vacation_start_date", vacation.getStartDate());
        intent.putExtra("vacation_end_date", vacation.getEndDate());
        startActivity(intent);
    }
}