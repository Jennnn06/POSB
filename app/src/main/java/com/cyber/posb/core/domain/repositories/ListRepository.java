package com.cyber.posb.core.domain.repositories;

import com.cyber.posb.common.base.BaseResult;
import com.cyber.posb.core.domain.model.Sale2;

import java.util.List;
import java.util.function.Consumer;

public interface ListRepository {
    void fetchByDateRange(
            String startDate,
            String endDate,
            Consumer<BaseResult<List<Sale2>>> callback
    );
}
