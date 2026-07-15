package com.cyber.posb.features.login;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.cyber.posb.common.base.BaseResult;
import com.cyber.posb.core.domain.model.Servers;
import com.cyber.posb.core.domain.usecases.login.LoginUseCase;
import com.cyber.posb.core.domain.usecases.servers.GetServersUseCase;

import java.util.List;
import java.util.function.Consumer;

import javax.inject.Inject;

import dagger.hilt.android.lifecycle.HiltViewModel;

@HiltViewModel
public class LoginViewModel extends ViewModel {
    private final GetServersUseCase getServersUseCase;
    private final LoginUseCase loginUseCase;

    @Inject
    public LoginViewModel(GetServersUseCase getServersUseCase, LoginUseCase loginUseCase) {
        this.getServersUseCase = getServersUseCase;
        this.loginUseCase = loginUseCase;
    }

    /** Actions */
    public void login(
            String branch,
            String username,
            String password,
            Consumer<BaseResult<Void>> callback
    ) {
        loginUseCase.execute(branch, username, password, callback);
    }

    /** Getters */
    public LiveData<List<Servers>> getServers() {
        return getServersUseCase.executeLive();
    }
}
