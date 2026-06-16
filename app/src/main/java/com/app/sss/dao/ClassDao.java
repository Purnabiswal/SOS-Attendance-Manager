package com.app.sss.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.app.sss.Entity.ClassEntity;

import java.util.List;

@Dao
public interface ClassDao {
    @Query("SELECT * FROM ClassEntity WHERE parentDb = :dbName")
    List<ClassEntity> getAllClasses(String dbName);
    @Insert void insert(ClassEntity entity);
}
