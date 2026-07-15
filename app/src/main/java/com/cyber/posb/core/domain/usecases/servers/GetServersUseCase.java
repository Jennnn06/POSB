package com.cyber.posb.core.domain.usecases.servers;

import androidx.lifecycle.LiveData;

import com.cyber.posb.core.domain.model.Servers;
import com.cyber.posb.core.domain.repositories.ServersRepository;

import java.util.List;

import javax.inject.Inject;

public class GetServersUseCase {
    private final ServersRepository repository;

    @Inject
    public GetServersUseCase(ServersRepository repository) {
        this.repository = repository;
    }

    public LiveData<List<Servers>> executeLive() {
        return repository.getServersLive();
    }
}
