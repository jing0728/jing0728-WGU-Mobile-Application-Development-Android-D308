package com.example.vacationscheduler;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.vacationscheduler.adapters.VacationAdapter;
import com.example.vacationscheduler.database.VacationDatabase;
import com.example.vacationscheduler.entities.Vacation;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.List;

public class VacationListActivity extends AppCompatActivity implements VacationAdapter.OnVacationClickListener {
    private RecyclerView recyclerView;
    private VacationAdapter adapter;
    private VacationDatabase database;
    private List<Vacation> vacations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vacation_list);

        database = VacationDatabase.getInstance(this);

        initViews();
        loadVacations();
    }

    private void initViews() {
        recyclerView = findViewById(R.id.recycler_view_vacations);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        FloatingActionButton fab = findViewById(R.id.fab_add_vacation);
        fab.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(VacationListActivity.this, VacationDetailActivity.class);
                startActivity(intent);
            }
        });
    }

    private void loadVacations() {
        vacations = database.vacationDao().getAllVacations();
        adapter = new VacationAdapter(vacations, this);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadVacations();
    }

    @Override
    public void onVacationClick(Vacation vacation) {
        Intent intent = new Intent(this, VacationDetailActivity.class);
        intent.putExtra("vacation_id", vacation.getVacationId());
        startActivity(intent);
    }
}