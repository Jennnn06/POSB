package com.cyber.posb.core.data.repositories;

import com.cyber.posb.common.base.BaseResult;
import com.cyber.posb.core.data.network.api.AuthApi;
import com.cyber.posb.core.data.network.dto.ApiResponseWithData;
import com.cyber.posb.core.data.network.dto.features.LoginData;
import com.cyber.posb.core.domain.repositories.LoginRepository;

import java.io.IOException;
import java.util.function.Consumer;

import javax.inject.Inject;

import retrofit2.Call;
import retrofit2.Response;

public class LoginRepositoryImpl implements LoginRepository {
    private final AuthApi authApi;

    @Inject
    public LoginRepositoryImpl(AuthApi authApi) {
        this.authApi = authApi;
    }

    @Override
    public void login(
            String branch,
            String username,
            String password,
            Consumer<BaseResult<String>> callback
    ) {
        Call<LoginData> call = authApi.login(branch, username, password);

        try {
            Response<LoginData> response = call.execute();

            if (response.isSuccessful() && response.body() != null && response.body().isSuccess()) {
                String loggedInUsername = response.body().getUsername();
                callback.accept(BaseResult.success(loggedInUsername));
            } else {
                String errorMsg = (response.body() != null && response.body().getMessage() != null)
                        ? response.body().getMessage()
                        : "Invalid username or password.";
                callback.accept(BaseResult.error(errorMsg));
            }
        } catch (IOException e) {
            callback.accept(BaseResult.error("Network error: " + e.getMessage()));
        } catch (Exception e) {
            callback.accept(BaseResult.error("Unexpected error: " + e.getMessage()));
        }
    }
}
