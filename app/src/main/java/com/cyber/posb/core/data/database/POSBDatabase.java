package com.cyber.posb.core.data.database;

import androidx.room.Database;
import androidx.room.RoomDatabase;

import com.cyber.posb.core.data.database.dao.ServersDao;
import com.cyber.posb.core.data.database.entity.ServersEntity;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@Database(entities = {
        ServersEntity.class
}, version = 1, exportSchema = false)
public abstract class POSBDatabase extends RoomDatabase {
    private static final int NUMBER_OF_THREADS = 4;
    public static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(NUMBER_OF_THREADS);

    // DAOs
    public abstract ServersDao serversDao();
}
