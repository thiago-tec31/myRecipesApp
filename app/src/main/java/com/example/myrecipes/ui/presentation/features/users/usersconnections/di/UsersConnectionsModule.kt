package com.example.myrecipes.ui.presentation.features.users.usersconnections.di

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.users.usersconnections.data.repository.UsersConnectionsRepositoryImpl
import com.example.myrecipes.ui.presentation.features.users.usersconnections.data.source.UsersConnectionsRemoteDataSourceImpl
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.repository.UsersConnectionsRepository
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.source.UsersConnectionsRemoteDataSource
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.usecase.GetUsersConnectionsUseCase
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.usecase.GetUsersConnectionsUseCaseImpl
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.usecase.RemoveConnectionUseCase
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.usecase.RemoveConnectionUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object UsersConnectionsModule {

    @Provides
    @Singleton
    fun provideUsersConnectionsRemoteDataSource(
        serviceApi: RecipesServiceApi
    ) : UsersConnectionsRemoteDataSource {
        return UsersConnectionsRemoteDataSourceImpl(serviceApi)
    }

    @Provides
    @Singleton
    fun provideUsersConnectionsRepository(
        remoteDataSource: UsersConnectionsRemoteDataSource,
        dispatcherProvider: DispatcherProvider
    ) : UsersConnectionsRepository {
        return UsersConnectionsRepositoryImpl(remoteDataSource, dispatcherProvider)
    }

    @Provides
    @Singleton
    fun provideGetUsersConnectionsUseCase(
        usersConnectionsRepository: UsersConnectionsRepository
    ) : GetUsersConnectionsUseCase {
        return GetUsersConnectionsUseCaseImpl(usersConnectionsRepository)
    }

    @Provides
    @Singleton
    fun provideRemoveConnectionUseCase(
        usersConnectionsRepository: UsersConnectionsRepository
    ) : RemoveConnectionUseCase {
        return RemoveConnectionUseCaseImpl(usersConnectionsRepository)
    }
}