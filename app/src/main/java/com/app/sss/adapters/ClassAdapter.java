package com.app.sss.adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.sss.Entity.ClassEntity;
import com.app.sss.Entity.StudentEntity;
import com.app.sss.R;
import com.app.sss.database.AppDatabase;

import java.util.Arrays;
import java.util.List;

public class ClassAdapter extends RecyclerView.Adapter<ClassAdapter.ViewHolder> {

    private final List<ClassEntity> classes;
    private final AppDatabase db;

    public ClassAdapter(List<ClassEntity> classes, AppDatabase db) {
        this.classes = classes;
        this.db = db;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_class, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ClassEntity cls = classes.get(position);
        holder.txtClassName.setText(cls.name);

        Context context = holder.itemView.getContext();
        List<StudentEntity> students = db.studentDao().getStudents(cls.name, cls.parentDb);
        StudentAdapter adapter = new StudentAdapter(students);
        holder.recyclerStudents.setAdapter(adapter);
        holder.recyclerStudents.setLayoutManager(new LinearLayoutManager(context));

        // Add student pop-up
        holder.btnAddStudent.setOnClickListener(v -> {
            View dialogView = LayoutInflater.from(context).inflate(R.layout.dialog_add_student, null);
            EditText editStudents = dialogView.findViewById(R.id.editStudents);

            new AlertDialog.Builder(context)
                    .setTitle("Add Students (comma separated)")
                    .setView(dialogView)
                    .setPositiveButton("Add", (d, w) -> {
                        String input = editStudents.getText().toString().trim();
                        if (input.isEmpty()) {
                            Toast.makeText(context, "Enter at least one name", Toast.LENGTH_SHORT).show();
                            return;
                        }
                        List<String> names = Arrays.asList(input.split(","));
                        for (String n : names) {
                            String name = n.trim();
                            if (!name.isEmpty()) {
                                db.studentDao().insert(new StudentEntity(name, cls.name, cls.parentDb));
                            }
                        }
                        // refresh list
                        adapter.updateStudents(db.studentDao().getStudents(cls.name, cls.parentDb));
                    })
                    .setNegativeButton("Cancel", null)
                    .show();
        });
    }

    @Override
    public int getItemCount() {
        return classes.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtClassName;
        ImageButton btnAddStudent;
        RecyclerView recyclerStudents;
        LinearLayout container;

        ViewHolder(View v) {
            super(v);
            txtClassName = v.findViewById(R.id.txtClassName);
            btnAddStudent = v.findViewById(R.id.btnAddStudent);
            recyclerStudents = v.findViewById(R.id.recyclerStudents);
            container = v.findViewById(R.id.container);
        }
    }
}
