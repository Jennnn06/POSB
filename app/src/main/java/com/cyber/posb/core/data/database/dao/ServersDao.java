package com.cyber.posb.core.data.database.dao;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.cyber.posb.core.data.database.entity.ServersEntity;

import java.util.List;

@Dao
public interface ServersDao {
    @Query("SELECT * FROM servers")
    List<ServersEntity> getServers();

    @Query("SELECT * FROM servers")
    LiveData<List<ServersEntity>> getServersLive();

    @Insert
    void insert(ServersEntity e);

    @Update
    void update(ServersEntity e);

    @Delete
    void delete(ServersEntity e);
}
