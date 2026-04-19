package com.example.myrecipes.ui.presentation.features.shared.di

import com.example.myrecipes.core.data.local.datastore.DataStoreLocalDataSource
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.shared.data.repository.ReadQrcodeRepositoryImpl
import com.example.myrecipes.ui.presentation.features.shared.data.source.ReadQrcodeWSDataSourceImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.ReadQrcodeRepository
import com.example.myrecipes.ui.presentation.features.shared.domain.source.ReadQrcodeWSDataSource
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadCloseQrcodeConnectionUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadCloseQrcodeConnectionUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadObserverQrcodeEventsUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadObserverQrcodeEventsUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadObserverQrcodeMessagesUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadObserverQrcodeMessagesUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadOpenQrcodeConnectionUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadOpenQrcodeConnectionUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadSendQrcodeMessagesUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.read.ReadSendQrcodeMessagesUseCaseImpl
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object ReadQrcodeModule {

    @Provides
    @Singleton
    fun provideReadQrcodeWSRemoteDataSource(
        localDataSource: DataStoreLocalDataSource,
        dispatcherProvider: DispatcherProvider,
        client: HttpClient,
        gson: Gson
    ): ReadQrcodeWSDataSource {
        return ReadQrcodeWSDataSourceImpl(
            localDataSource = localDataSource,
            dispatcherProvider = dispatcherProvider,
            client = client,
            gson = gson
        )
    }

    @Provides
    @Singleton
    fun provideReadQrcodeRepository(
        remoteDataSource: ReadQrcodeWSDataSource,
        dispatcherProvider: DispatcherProvider
    ): ReadQrcodeRepository {
        return ReadQrcodeRepositoryImpl(remoteDataSource, dispatcherProvider)
    }

    @Provides
    @Singleton
    fun provideReadOpenQrCodeConnectionUseCase(
        readQrcodeRepository: ReadQrcodeRepository
    ): ReadOpenQrcodeConnectionUseCase {
        return ReadOpenQrcodeConnectionUseCaseImpl(readQrcodeRepository)
    }

    @Provides
    @Singleton
    fun provideReadCloseQrCodeConnectionUseCase(
        readQrcodeRepository: ReadQrcodeRepository
    ): ReadCloseQrcodeConnectionUseCase {
        return ReadCloseQrcodeConnectionUseCaseImpl(readQrcodeRepository)
    }

    @Provides
    @Singleton
    fun provideReadSendQrCodeMessagesUseCase(
        readQrcodeRepository: ReadQrcodeRepository
    ): ReadSendQrcodeMessagesUseCase {
        return ReadSendQrcodeMessagesUseCaseImpl(readQrcodeRepository)
    }

    @Provides
    @Singleton
    fun provideReadObserverQrCodeMessagesUseCase(
        readQrcodeRepository: ReadQrcodeRepository
    ): ReadObserverQrcodeMessagesUseCase {
        return ReadObserverQrcodeMessagesUseCaseImpl(readQrcodeRepository)
    }

    @Provides
    @Singleton
    fun provideReadObserverQrCodeEventsUseCase(
        readQrcodeRepository: ReadQrcodeRepository
    ): ReadObserverQrcodeEventsUseCase {
        return ReadObserverQrcodeEventsUseCaseImpl(readQrcodeRepository)
    }

}