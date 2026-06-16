package com.app.sss.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class StudentEntity {
    @PrimaryKey(autoGenerate = true) public int id;
    @ColumnInfo public String name;
    @ColumnInfo public String className;
    @ColumnInfo public String parentDb;
    public StudentEntity(String name, String className, String parentDb) {
        this.name = name;
        this.className = className;
        this.parentDb = parentDb;
    }
}
