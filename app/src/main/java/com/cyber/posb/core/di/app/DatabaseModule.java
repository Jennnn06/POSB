package com.cyber.posb.core.di.app;

import android.content.Context;
import android.database.Cursor;

import androidx.annotation.NonNull;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.cyber.posb.core.data.database.POSBDatabase;
import com.cyber.posb.core.data.database.dao.ServersDao;

import java.util.concurrent.Executor;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class DatabaseModule {
    @Provides
    @Singleton
    public POSBDatabase provideDatabase(@ApplicationContext Context context, Executor executor) {
        return Room.databaseBuilder(context, POSBDatabase.class, "posb_db")
                .addCallback(new RoomDatabase.Callback() {
                    @Override
                    public void onCreate(@NonNull SupportSQLiteDatabase db) {
                        super.onCreate(db);
                        executor.execute(() -> initializeDefaultData(db));
                    }

                    @Override
                    public void onOpen(@NonNull SupportSQLiteDatabase db) {
                        super.onOpen(db);
                        executor.execute(() -> ensureDefaultData(db));
                    }
                })
                .fallbackToDestructiveMigration()
                .build();
    }

    private void initializeDefaultData(SupportSQLiteDatabase db) {
        db.execSQL("INSERT INTO servers (server_name, server_url) VALUES ('DEVELOPMENT', 'https://mk-kitchens.com/')");
//        db.execSQL("INSERT INTO servers (server_name, server_url) VALUES ('DEVELOPMENT2', 'https://cyber-front.co/')");
//        db.execSQL("INSERT INTO servers (server_name, server_url) VALUES ('PROD1', 'https://server2.com/')");
    }

    private void ensureDefaultData(SupportSQLiteDatabase db) {
        try (Cursor cursor = db.query("SELECT COUNT(*) FROM servers")) {
            if (cursor.moveToFirst() && cursor.getInt(0) == 0) {
                initializeDefaultData(db);
            }
        }
    }

    @Provides
    @Singleton
    public Executor provideDatabaseExecutor() {
        return POSBDatabase.databaseWriteExecutor;
    }

    /** DAOs */
    @Provides
    public ServersDao provideAdminServerDao(POSBDatabase db) {
        return db.serversDao();
    }
}
