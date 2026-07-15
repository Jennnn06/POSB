package com.cyber.posb.core.data.repositories;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.Transformations;

import com.cyber.posb.core.data.database.dao.ServersDao;
import com.cyber.posb.core.data.database.mappers.ServersMapper;
import com.cyber.posb.core.domain.model.Servers;
import com.cyber.posb.core.domain.repositories.ServersRepository;

import java.util.List;

import javax.inject.Inject;

public class ServersRepositoryImpl implements ServersRepository {
    private final ServersDao dao;

    @Inject
    public ServersRepositoryImpl(ServersDao dao) {
        this.dao = dao;
    }

    @Override
    public LiveData<List<Servers>> getServersLive() {
        return Transformations.map(
                dao.getServersLive(),
                ServersMapper::fromEntity
        );
    }
}
