package com.app.sss.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.app.sss.Entity.StudentEntity;

import java.util.List;

@Dao
public interface StudentDao {
    @Query("SELECT * FROM StudentEntity WHERE className = :className AND parentDb = :dbName")
    List<StudentEntity> getStudents(String className, String dbName);
    @Insert void insert(StudentEntity entity);
}
