package com.cyber.posb.core.data.network.api;

import com.cyber.posb.core.data.network.dto.ApiResponseWithData;
import com.cyber.posb.core.data.network.dto.features.LoginData;

import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.POST;

public interface AuthApi {
    @FormUrlEncoded
    @POST("login")
    Call<LoginData> login(
            @Field("branch") String branch,
            @Field("username") String username,
            @Field("password") String password
    );
}
