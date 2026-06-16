package com.app.sss;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.app.sss.Activities.ClassesActivity;
import com.app.sss.Entity.DatabaseEntity;
import com.app.sss.adapters.DatabaseAdapter;
import com.app.sss.database.AppDatabase;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private DatabaseAdapter adapter;
    private AppDatabase db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerDatabases);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        db = AppDatabase.getInstance(this);
        loadDatabases();

        FloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setOnClickListener(v -> showAddDatabaseDialog());
    }

    private void loadDatabases() {
        List<DatabaseEntity> list = db.databaseDao().getAllDatabases();
        adapter = new DatabaseAdapter(list, this::openDatabase);
        recyclerView.setAdapter(adapter);
    }

    private void openDatabase(DatabaseEntity entity) {
        Intent i = new Intent(this, ClassesActivity.class);
        i.putExtra("dbName", entity.name);
        startActivity(i);
    }

    private void showAddDatabaseDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.dialog_add, null);
        EditText editText = dialogView.findViewById(R.id.editName);

        new AlertDialog.Builder(this)
                .setTitle("Create New Database")
                .setView(dialogView)
                .setPositiveButton("Create", (d, w) -> {
                    String name = editText.getText().toString().trim();
                    if (!name.isEmpty()) {
                        db.databaseDao().insert(new DatabaseEntity(name));
                        loadDatabases();
                    } else {
                        Toast.makeText(this, "Name required", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
