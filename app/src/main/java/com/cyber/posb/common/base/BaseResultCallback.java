package com.cyber.posb.common.base;

import android.os.Handler;
import android.os.Looper;

import java.util.function.Consumer;

public class BaseResultCallback {
    protected <T> void post(Consumer<BaseResult<T>> callback, BaseResult<T> baseResult) {
        new Handler(Looper.getMainLooper()).post(() -> callback.accept(baseResult));
    }
}
