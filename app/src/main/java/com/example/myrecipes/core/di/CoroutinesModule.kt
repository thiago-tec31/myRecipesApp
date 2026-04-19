package com.example.myrecipes.core.di

import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.core.util.DispatcherProviderImpl
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface CoroutinesModule {

    @Binds
    fun provideDispatchersProvider(dispatcherProvider: DispatcherProviderImpl): DispatcherProvider
}