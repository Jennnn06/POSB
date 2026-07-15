package com.cyber.posb.core.domain.repositories;

import androidx.lifecycle.LiveData;

import com.cyber.posb.core.domain.model.Servers;

import java.util.List;

public interface ServersRepository {
    LiveData<List<Servers>> getServersLive();
}
