package com.cyber.posb.core.data.repositories;

import com.cyber.posb.common.base.BaseResult;
import com.cyber.posb.core.data.network.api.SalesApi;
import com.cyber.posb.core.data.network.dto.ApiResponseWithData;
import com.cyber.posb.core.domain.model.Sale2;
import com.cyber.posb.core.domain.repositories.ListRepository;

import java.io.IOException;
import java.util.List;
import java.util.function.Consumer;

import javax.inject.Inject;

import retrofit2.Call;
import retrofit2.Response;

public class ListRepositoryImpl implements ListRepository {
    private final SalesApi salesApi;

    @Inject
    public ListRepositoryImpl(SalesApi salesApi) {
        this.salesApi = salesApi;
    }

    @Override
    public void fetchByDateRange(String startDate, String endDate, Consumer<BaseResult<List<Sale2>>> callback) {
        Call<ApiResponseWithData<List<Sale2>>> call = salesApi.fetchByDate(startDate, endDate);

        try {
            Response<ApiResponseWithData<List<Sale2>>> response = call.execute();

            if (response.isSuccessful() && response.body() != null) {
                callback.accept(BaseResult.success(response.body().getData()));
            } else {
                String errorMsg = (response.body() != null && response.body().getMessage() != null)
                        ? response.body().getMessage()
                        : "Failed to fetch sales for the selected date range.";
                callback.accept(BaseResult.error(errorMsg));
            }
        } catch (IOException e) {
            callback.accept(BaseResult.error("Network error: " + e.getMessage()));
        } catch (Exception e) {
            callback.accept(BaseResult.error("Unexpected error: " + e.getMessage()));
        }
    }
}
