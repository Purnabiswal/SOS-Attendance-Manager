package com.app.sss.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.app.sss.Entity.StudentEntity;
import com.app.sss.R;

import java.util.ArrayList;
import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.ViewHolder> {

    private List<StudentEntity> students;
    private final List<StudentEntity> selectedStudents = new ArrayList<>();

    public StudentAdapter(List<StudentEntity> students) {
        this.students = students;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_student, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        StudentEntity st = students.get(position);
        holder.txtName.setText(st.name);
        holder.checkBox.setOnCheckedChangeListener(null);
        holder.checkBox.setChecked(selectedStudents.contains(st));

        holder.checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) selectedStudents.add(st);
            else selectedStudents.remove(st);
        });
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    public void updateStudents(List<StudentEntity> newList) {
        this.students = newList;
        notifyDataSetChanged();
    }

    public List<StudentEntity> getSelectedStudents() {
        return selectedStudents;
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        CheckBox checkBox;
        TextView txtName;

        ViewHolder(View v) {
            super(v);
            checkBox = v.findViewById(R.id.checkbox);
            txtName = v.findViewById(R.id.txtStudentName);
        }
    }
}
