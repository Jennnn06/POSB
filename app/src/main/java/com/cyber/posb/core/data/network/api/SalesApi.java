package com.cyber.posb.core.data.network.api;

import com.cyber.posb.core.data.network.dto.ApiResponseWithData;
import com.cyber.posb.core.domain.model.Sale2;

import java.util.List;

import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface SalesApi {
    @GET("sale2/fetchByDate")
    Call<ApiResponseWithData<List<Sale2>>> fetchByDate(
            @Query("startDate") String startDate,
            @Query("endDate") String endDate
    );
}
