package com.cyber.posb.core.domain.usecases.login;

import android.content.Context;

import com.cyber.posb.common.base.BaseResult;
import com.cyber.posb.common.base.BaseResultCallback;
import com.cyber.posb.core.device.UserPrefs;
import com.cyber.posb.core.domain.repositories.LoginRepository;

import java.util.concurrent.Executor;
import java.util.function.Consumer;

import javax.inject.Inject;

import dagger.hilt.android.qualifiers.ApplicationContext;

public class LoginUseCase extends BaseResultCallback {
    private final LoginRepository repository;
    private final Context appContext;
    private final Executor ioExecutor;

    @Inject
    public LoginUseCase(
            LoginRepository repository,
            @ApplicationContext Context appContext,
            Executor ioExecutor
    ) {
        this.repository = repository;
        this.appContext = appContext;
        this.ioExecutor = ioExecutor;
    }

    public void execute(
            String branch,
            String username,
            String password,
            Consumer<BaseResult<Void>> callback
    ) {
        ioExecutor.execute(() -> {
            try {
                repository.login(branch, username, password, result -> {
                    if (result.getStatus() == BaseResult.Status.SUCCESS) {
                        UserPrefs.setLoggedInUsername(appContext, result.getData());
                        post(callback, BaseResult.success(null));
                    } else {
                        post(callback, BaseResult.error(result.getMessage()));
                    }
                });
            } catch (Exception e) {
                post(callback, BaseResult.error(e.getMessage()));
            }
        });
    }
}
