package com.app.sss.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class DatabaseEntity {
    @PrimaryKey(autoGenerate = true) public int id;
    @ColumnInfo
    public String name;
    public DatabaseEntity(String name) { this.name = name; }
}

