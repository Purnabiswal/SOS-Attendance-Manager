package com.app.sss.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class ClassEntity {
    @PrimaryKey(autoGenerate = true) public int id;
    @ColumnInfo public String name;
    @ColumnInfo public String parentDb;
    public ClassEntity(String name, String parentDb) {
        this.name = name;
        this.parentDb = parentDb;
    }
}
