package com.app.sss.database;

import android.content.Context;


import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

import com.app.sss.Entity.ClassEntity;
import com.app.sss.Entity.DatabaseEntity;
import com.app.sss.Entity.StudentEntity;
import com.app.sss.dao.ClassDao;
import com.app.sss.dao.DatabaseDao;
import com.app.sss.dao.StudentDao;

@Database(entities = {DatabaseEntity.class, ClassEntity.class, StudentEntity.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    private static AppDatabase instance;

    public abstract DatabaseDao databaseDao();
    public abstract ClassDao classDao();
    public abstract StudentDao studentDao();

    public static synchronized AppDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room.databaseBuilder(context.getApplicationContext(),
                    AppDatabase.class, "local_storage.db")
                    .allowMainThreadQueries()
                    .build();
        }
        return instance;
    }
}
