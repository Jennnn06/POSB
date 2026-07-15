package com.cyber.posb.core.di.app;

import android.content.Context;

import com.cyber.posb.core.data.network.RetrofitProvider;
import com.cyber.posb.core.data.network._config.interceptors.BaseUrlInterceptor;
import com.cyber.posb.core.data.network._config.interceptors.HeaderInterceptor;
import com.cyber.posb.core.data.network.api.AuthApi;
import com.cyber.posb.core.data.network.api.SalesApi;

import java.util.concurrent.TimeUnit;

import javax.inject.Singleton;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.android.qualifiers.ApplicationContext;
import dagger.hilt.components.SingletonComponent;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;

@Module
@InstallIn(SingletonComponent.class)
public abstract class NetworkModule {

    @Provides
    @Singleton
    public static OkHttpClient provideOkHttpClient(@ApplicationContext Context context) {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        return new OkHttpClient.Builder()
                .connectTimeout(60, TimeUnit.SECONDS)
                .writeTimeout(90, TimeUnit.SECONDS)
                .readTimeout(60, TimeUnit.SECONDS)
                .addInterceptor(loggingInterceptor)
                .addInterceptor(new BaseUrlInterceptor(context))
                .addInterceptor(new HeaderInterceptor(context))
                .retryOnConnectionFailure(true)
                .build();
    }

    @Provides
    public static Retrofit provideRetrofit(RetrofitProvider retrofitProvider) {
        return retrofitProvider.getRetrofit();
    }

    /** Settings */
    @Provides
    public static AuthApi provideAuthApi(Retrofit retrofit) {
        return retrofit.create(AuthApi.class);
    }

    @Provides
    public static SalesApi provideSalesApi(Retrofit retrofit) {
        return retrofit.create(SalesApi.class);
    }
}
