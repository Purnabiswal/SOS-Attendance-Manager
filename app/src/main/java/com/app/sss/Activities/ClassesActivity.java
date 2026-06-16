package com.app.sss.Activities;


import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.sss.Entity.ClassEntity;
import com.app.sss.Entity.StudentEntity;
import com.app.sss.R;
import com.app.sss.adapters.ClassAdapter;
import com.app.sss.database.AppDatabase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class ClassesActivity extends AppCompatActivity {

    private AppDatabase db;
    private String dbName;
    private RecyclerView recyclerView;
    private ClassAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_classes);

        dbName = getIntent().getStringExtra("dbName");
        TextView title = findViewById(R.id.txtDbName);
        title.setText(dbName);

        recyclerView = findViewById(R.id.recyclerClasses);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        db = AppDatabase.getInstance(this);
        loadClasses();

        FloatingActionButton fab = findViewById(R.id.fabNext);


        fab.setOnClickListener(v -> {
            List<ClassEntity> classList = db.classDao().getAllClasses(dbName);
            List<StudentEntity> selected = new ArrayList<>();

            for (ClassEntity cls : classList) {
                List<StudentEntity> students = db.studentDao().getStudents(cls.name, dbName);
                for (StudentEntity st : students) {
                    // If you maintain selection in DB or static list, collect here
                }
            }

            // TODO: Pass via Intent to third screen
        });

    }

    private void loadClasses() {
        List<ClassEntity> list = db.classDao().getAllClasses(dbName);
        adapter = new ClassAdapter(list, db);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_classes, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.add_class) {
            showAddClassDialog();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void showAddClassDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add, null);
        EditText editText = dialogView.findViewById(R.id.editName);

        new AlertDialog.Builder(this)
                .setTitle("Add Class")
                .setView(dialogView)
                .setPositiveButton("Add", (d, w) -> {
                    String name = editText.getText().toString().trim();
                    if (!name.isEmpty()) {
                        db.classDao().insert(new ClassEntity(name, dbName));
                        loadClasses();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
