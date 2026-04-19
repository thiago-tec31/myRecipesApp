package com.example.myrecipes.ui.presentation.features.shared.di

import com.example.myrecipes.core.data.decoder.AndroidBitmapDecoder
import com.example.myrecipes.core.data.local.datastore.DataStoreLocalDataSource
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.auth.register.domain.source.RegisterUserRemoteDataSource
import com.example.myrecipes.ui.presentation.features.shared.data.repository.CreateQrcodeRepositoryImpl
import com.example.myrecipes.ui.presentation.features.shared.data.source.CreateQrcodeWSDataSourceImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.repository.CreateQrcodeRepository
import com.example.myrecipes.ui.presentation.features.shared.domain.source.CreateQrcodeWSDataSource
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.CloseQrcodeConnectionUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.CloseQrcodeConnectionUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.DecodeQrcodeUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.DecodeQrcodeUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.ObserveQrCodeEventsUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.ObserveQrCodeEventsUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.ObserveQrCodeMessagesUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.ObserveQrCodeMessagesUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.OpenQrCodeConnectionUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.OpenQrCodeConnectionUseCaseImpl
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.SendQrcodeMessageUseCase
import com.example.myrecipes.ui.presentation.features.shared.domain.usecase.create.SendQrcodeMessageUseCaseImpl
import com.google.gson.Gson
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import io.ktor.client.HttpClient
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object CreateQrcodeModule {

    @Provides
    @Singleton
    fun provideCreateQrcodeWSRemoteDataSource(
        localDataSource: DataStoreLocalDataSource,
        dispatcherProvider: DispatcherProvider,
        client: HttpClient,
        gson: Gson
    ): CreateQrcodeWSDataSource {
        return CreateQrcodeWSDataSourceImpl(
            localDataSource = localDataSource,
            dispatcherProvider = dispatcherProvider,
            client = client,
            gson = gson
        )
    }

    @Provides
    @Singleton
    fun provideCreateQrcodeRepository(
        remoteDataSource: CreateQrcodeWSDataSource,
        dispatcherProvider: DispatcherProvider
    ): CreateQrcodeRepository {
        return CreateQrcodeRepositoryImpl(remoteDataSource, dispatcherProvider)
    }

    @Provides
    @Singleton
    fun provideOpenQrCodeConnectionUseCase(
        createQrcodeRepository: CreateQrcodeRepository
    ): OpenQrCodeConnectionUseCase {
        return OpenQrCodeConnectionUseCaseImpl(createQrcodeRepository)
    }

    @Provides
    @Singleton
    fun provideCloseQrCodeConnectionUseCase(
        createQrcodeRepository: CreateQrcodeRepository
    ): CloseQrcodeConnectionUseCase {
        return CloseQrcodeConnectionUseCaseImpl(createQrcodeRepository)
    }

    @Provides
    @Singleton
    fun provideDecodeUseCase(
        androidBitmapDecoder: AndroidBitmapDecoder,
        dispatcherProvider: DispatcherProvider
    ): DecodeQrcodeUseCase {
        return DecodeQrcodeUseCaseImpl(androidBitmapDecoder, dispatcherProvider)
    }

    @Provides
    @Singleton
    fun provideSendDecodeMessagesUseCase(
        createQrcodeRepository: CreateQrcodeRepository
    ): SendQrcodeMessageUseCase {
        return SendQrcodeMessageUseCaseImpl(createQrcodeRepository)
    }

    @Provides
    @Singleton
    fun provideObserverQrcodeMessagesUseCase(
        createQrcodeRepository: CreateQrcodeRepository
    ): ObserveQrCodeMessagesUseCase {
        return ObserveQrCodeMessagesUseCaseImpl(createQrcodeRepository)
    }

    @Provides
    @Singleton
    fun provideObserverQrcodeEventsUseCase(
        createQrcodeRepository: CreateQrcodeRepository
    ): ObserveQrCodeEventsUseCase {
        return ObserveQrCodeEventsUseCaseImpl(createQrcodeRepository)
    }

}