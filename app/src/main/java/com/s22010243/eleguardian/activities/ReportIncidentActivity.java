package com.s22010243.eleguardian.activities;

import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.s22010243.eleguardian.R;
import com.s22010243.eleguardian.database.DatabaseHelper;

public class ReportIncidentActivity extends AppCompatActivity {

    EditText etType, etLocation, etDescription;
    Button btnSave;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_report_incident);

        // Initialize DB
        db = new DatabaseHelper(this);

        // Link UI
        etType = findViewById(R.id.etType);
        etLocation = findViewById(R.id.etLocation);
        etDescription = findViewById(R.id.etDescription);
        btnSave = findViewById(R.id.btnSaveIncident);

        // Button Click
        btnSave.setOnClickListener(v -> saveIncident());
    }

    private void saveIncident() {

        String type = etType.getText().toString().trim();
        String location = etLocation.getText().toString().trim();
        String description = etDescription.getText().toString().trim();

        // Validation
        if (TextUtils.isEmpty(type)) {
            etType.setError("Enter incident type");
            etType.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(location)) {
            etLocation.setError("Enter location");
            etLocation.requestFocus();
            return;
        }

        if (TextUtils.isEmpty(description)) {
            etDescription.setError("Enter description");
            etDescription.requestFocus();
            return;
        }

        // Default status
        String status = "ACTIVE";

        boolean inserted = db.insertIncident(type, location, description, status);

        if (inserted) {
            Toast.makeText(this, "Incident Saved Successfully", Toast.LENGTH_SHORT).show();

            // Clear fields
            etType.setText("");
            etLocation.setText("");
            etDescription.setText("");

        } else {
            Toast.makeText(this, "Error saving incident", Toast.LENGTH_SHORT).show();
        }
    }
}