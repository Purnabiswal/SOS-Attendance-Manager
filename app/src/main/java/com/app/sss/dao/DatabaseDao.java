package com.app.sss.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.app.sss.Entity.ClassEntity;
import com.app.sss.Entity.DatabaseEntity;
import com.app.sss.Entity.StudentEntity;

import java.util.List;

@Dao
public interface DatabaseDao {
    @Query("SELECT * FROM DatabaseEntity")
    List<DatabaseEntity> getAllDatabases();
    @Insert
    void insert(DatabaseEntity entity);
}

