package com.cyber.posb.core.domain.repositories;

import com.cyber.posb.common.base.BaseResult;

import java.util.function.Consumer;

public interface LoginRepository {
    void login(
            String branch,
            String username,
            String password,
            Consumer<BaseResult<String>> callback
    );
}
