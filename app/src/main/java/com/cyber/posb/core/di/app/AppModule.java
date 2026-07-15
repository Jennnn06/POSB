package com.cyber.posb.core.di.app;

import com.cyber.posb.core.di.qualifiers.IoExecutor;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

import dagger.Module;
import dagger.Provides;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public class AppModule {
    @Provides
    @IoExecutor
    static Executor provideIoExecutor() {
        return Executors.newFixedThreadPool(4);
    }

}
