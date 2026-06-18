package com.s22010243.eleguardian.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.s22010243.eleguardian.R;
import com.s22010243.eleguardian.database.DatabaseHelper;
import com.s22010243.eleguardian.models.Report;

import java.util.List;

public class IncidentAdapter extends RecyclerView.Adapter<IncidentAdapter.ViewHolder> {

    Context context;
    List<Report> list;
    DatabaseHelper db;

    public IncidentAdapter(Context context, List<Report> list) {
        this.context = context;
        this.list = list;
        db = new DatabaseHelper(context);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_incident, parent, false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Report report = list.get(position);

        // SET DATA
        holder.txtType.setText(report.getType());
        holder.txtLocation.setText(report.getLocation());
        holder.txtDescription.setText(report.getDescription());
        holder.txtStatus.setText(report.getStatus());

        // DELETE
        holder.btnDelete.setOnClickListener(v -> {
            new AlertDialog.Builder(context)
                    .setTitle("Delete Incident")
                    .setMessage("Are you sure you want to delete this?")
                    .setPositiveButton("Yes", (dialog, which) -> {

                        db.deleteIncident(report.getId());

                        list.remove(position);
                        notifyDataSetChanged();

                        Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();
                    })
                    .setNegativeButton("No", null)
                    .show();
        });

        // EDIT
        holder.btnEdit.setOnClickListener(v -> {

            View dialogView = LayoutInflater.from(context)
                    .inflate(R.layout.dialog_edit_incident, null);

            EditText editType = dialogView.findViewById(R.id.editType);
            EditText editLocation = dialogView.findViewById(R.id.editLocation);
            EditText editDescription = dialogView.findViewById(R.id.editDescription);
            Button btnUpdate = dialogView.findViewById(R.id.btnUpdate);

            editType.setText(report.getType());
            editLocation.setText(report.getLocation());
            editDescription.setText(report.getDescription());

            AlertDialog dialog = new AlertDialog.Builder(context)
                    .setView(dialogView)
                    .create();

            btnUpdate.setOnClickListener(v1 -> {

                String newType = editType.getText().toString();
                String newLocation = editLocation.getText().toString();
                String newDescription = editDescription.getText().toString();

                db.updateIncident(
                        report.getId(),
                        newType,
                        newLocation,
                        newDescription,
                        report.getStatus()
                );

                // Update UI
                report.setType(newType);
                report.setLocation(newLocation);
                report.setDescription(newDescription);

                notifyDataSetChanged();
                dialog.dismiss();

                Toast.makeText(context, "Updated", Toast.LENGTH_SHORT).show();
            });

            dialog.show();
        });
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView txtType, txtLocation, txtDescription, txtStatus;
        Button btnEdit, btnDelete;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            txtType = itemView.findViewById(R.id.txtType);
            txtLocation = itemView.findViewById(R.id.txtLocation);
            txtDescription = itemView.findViewById(R.id.txtDescription);
            txtStatus = itemView.findViewById(R.id.txtStatus);

            btnEdit = itemView.findViewById(R.id.btnEdit);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}