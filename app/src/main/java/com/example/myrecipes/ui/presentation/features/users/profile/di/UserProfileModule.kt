package com.example.myrecipes.ui.presentation.features.users.profile.di

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.users.profile.data.repository.GetUserProfileRepositoryImpl
import com.example.myrecipes.ui.presentation.features.users.profile.data.source.GetUserProfileRemoteDataSourceImpl
import com.example.myrecipes.ui.presentation.features.users.profile.domain.repository.GetUserProfileRepository
import com.example.myrecipes.ui.presentation.features.users.profile.domain.source.GetUserProfileRemoteDataSource
import com.example.myrecipes.ui.presentation.features.users.profile.domain.usecases.GetUserProfileUseCase
import com.example.myrecipes.ui.presentation.features.users.profile.domain.usecases.GetUserProfileUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UserProfileModule {

    @Provides
    @Singleton
    fun provideGetUserProfileRemoteDataSource(
        serviceApi: RecipesServiceApi
    ): GetUserProfileRemoteDataSource {
        return GetUserProfileRemoteDataSourceImpl(serviceApi)
    }


    @Provides
    @Singleton
    fun provideGetUserProfileRepository(
        remoteDataSource: GetUserProfileRemoteDataSource,
        dispatcherProvider: DispatcherProvider
    ): GetUserProfileRepository {
        return GetUserProfileRepositoryImpl(remoteDataSource, dispatcherProvider)
    }

    @Provides
    @Singleton
    fun provideGetUserProfileUseCase(
        getUserProfileRepository: GetUserProfileRepository
    ): GetUserProfileUseCase {
        return GetUserProfileUseCaseImpl(getUserProfileRepository)
    }
}