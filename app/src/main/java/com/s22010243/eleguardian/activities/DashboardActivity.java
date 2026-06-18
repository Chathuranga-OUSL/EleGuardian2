package com.s22010243.eleguardian.activities;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.s22010243.eleguardian.R;

public class DashboardActivity extends AppCompatActivity {

    Button btnCorridor;
    Button btnRailway;
    Button btnReport;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Initialize buttons
        btnCorridor = findViewById(R.id.btnCorridor);
        btnRailway = findViewById(R.id.btnRailway);
        btnReport = findViewById(R.id.btnReport);

        // Elephant Corridor Button
        btnCorridor.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    ElephantCorridorActivity.class);
            startActivity(intent);
        });

        // Railway Alert Button
        btnRailway.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    RailwayAlertActivity.class);
            startActivity(intent);
        });

        // Report Incident Button
        btnReport.setOnClickListener(v -> {
            Intent intent = new Intent(
                    DashboardActivity.this,
                    ReportIncidentActivity.class);
            startActivity(intent);
        });
    }
}