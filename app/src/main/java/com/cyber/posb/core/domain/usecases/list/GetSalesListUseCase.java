package com.cyber.posb.core.domain.usecases.list;

import com.cyber.posb.common.base.BaseResult;
import com.cyber.posb.common.base.BaseResultCallback;
import com.cyber.posb.core.domain.model.Sale2;
import com.cyber.posb.core.domain.repositories.ListRepository;

import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

import javax.inject.Inject;

public class GetSalesListUseCase extends BaseResultCallback {
    private final ListRepository repository;
    private final Executor ioExecutor;

    @Inject
    public GetSalesListUseCase(ListRepository repository, Executor ioExecutor) {
        this.repository = repository;
        this.ioExecutor = ioExecutor;
    }

    public void execute(String startDate, String endDate, Consumer<BaseResult<List<Sale2>>> callback) {
        ioExecutor.execute(() -> repository.fetchByDateRange(startDate, endDate, result -> post(callback, result)));
    }
}
