package com.cyber.posb.core.data.network;

import javax.inject.Inject;
import javax.inject.Singleton;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

@Singleton
public class RetrofitProvider {
    private final OkHttpClient client;
    private Retrofit retrofit;

    @Inject
    public RetrofitProvider(OkHttpClient client) {
        this.client = client;
    }

    // Public APIs
    public synchronized Retrofit getRetrofit() {
        if (retrofit == null) {
            retrofit = createRetrofit();
        }
        return retrofit;
    }

    // Clear retrofit
    public synchronized void resetRetrofit() {
        this.retrofit = null;
    }

    // Helper
    private Retrofit createRetrofit() {
        return new Retrofit.Builder()
                .baseUrl("https://placeholder/")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
    }
}
