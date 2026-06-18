package com.s22010243.eleguardian.activities;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.s22010243.eleguardian.R;
import com.s22010243.eleguardian.adapters.IncidentAdapter;
import com.s22010243.eleguardian.database.DatabaseHelper;
import com.s22010243.eleguardian.models.Report;

import java.util.ArrayList;
import java.util.List;

public class IncidentManagementActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Report> incidentList;
    DatabaseHelper db;
    IncidentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_incident_management);

        // 🔥 IMPORTANT: Match XML ID exactly
        recyclerView = findViewById(R.id.recyclerIncidents);

        // Safety check (avoid crash)
        if (recyclerView == null) {
            Toast.makeText(this, "RecyclerView not found!", Toast.LENGTH_LONG).show();
            return;
        }

        db = new DatabaseHelper(this);
        incidentList = new ArrayList<>();

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        adapter = new IncidentAdapter(this, incidentList);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadIncidents(); // 🔥 reload every time screen opens
    }

    private void loadIncidents() {

        incidentList.clear();

        Cursor cursor = db.getAllIncidents();

        if (cursor != null && cursor.getCount() > 0) {

            while (cursor.moveToNext()) {

                int id = cursor.getInt(0);
                String type = cursor.getString(1);
                String location = cursor.getString(2);
                String description = cursor.getString(3);
                String status = cursor.getString(4);

                incidentList.add(new Report(id, type, location, description, status));
            }

        } else {
            Toast.makeText(this, "No incidents found", Toast.LENGTH_SHORT).show();
        }

        if (cursor != null) {
            cursor.close();
        }

        adapter.notifyDataSetChanged(); // 🔥 refresh UI
    }
}