package com.cyber.posb.core.di.features;

import com.cyber.posb.core.data.repositories.ListRepositoryImpl;
import com.cyber.posb.core.data.repositories.LoginRepositoryImpl;
import com.cyber.posb.core.data.repositories.ServersRepositoryImpl;
import com.cyber.posb.core.domain.repositories.ListRepository;
import com.cyber.posb.core.domain.repositories.LoginRepository;
import com.cyber.posb.core.domain.repositories.ServersRepository;

import javax.inject.Singleton;

import dagger.Binds;
import dagger.Module;
import dagger.hilt.InstallIn;
import dagger.hilt.components.SingletonComponent;

@Module
@InstallIn(SingletonComponent.class)
public abstract class FeaturesModule {

    @Binds
    @Singleton
    public abstract ListRepository bindListRepository(ListRepositoryImpl listRepository);

    @Binds
    @Singleton
    public abstract LoginRepository bindLoginRepository(LoginRepositoryImpl loginRepository);

    @Binds
    @Singleton
    public abstract ServersRepository bindServersRepository(ServersRepositoryImpl serversRepository);

}
