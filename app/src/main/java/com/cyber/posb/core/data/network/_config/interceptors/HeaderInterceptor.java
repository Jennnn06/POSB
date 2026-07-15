package com.cyber.posb.core.data.network._config.interceptors;

import android.content.Context;

import androidx.annotation.NonNull;

import com.cyber.posb.core.device.SettingsPrefs;

import java.io.IOException;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

public class HeaderInterceptor implements Interceptor {
    private final Context context;

    public HeaderInterceptor(Context context) {
        this.context = context;
    }

    @NonNull
    @Override
    public Response intercept(@NonNull Chain chain) throws IOException {
        Request original = chain.request();
        Request.Builder builder = original.newBuilder();
        String branch = SettingsPrefs.getBranch(context);

        // Set branch in Header
        builder.header("branch", branch);

        return chain.proceed(builder.build());
    }
}
