package com.example.myrecipes.ui.presentation.features.auth.login.di

import com.example.myrecipes.core.data.local.datastore.DataStoreLocalDataSource
import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.auth.login.data.repository.LoginRepositoryImpl
import com.example.myrecipes.ui.presentation.features.auth.login.data.source.LoginRemoteDataSourceImpl
import com.example.myrecipes.ui.presentation.features.auth.login.domain.repository.LoginRepository
import com.example.myrecipes.ui.presentation.features.auth.login.domain.source.LoginRemoteDataSource
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.GetUserDataUseCase
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.GetUserDataUseCaseImpl
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.LoginUseCase
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.LoginUseCaseImpl
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.RemoveUserDataUseCase
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.RemoveUserDataUseCaseImpl
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.SaveUserDataUseCase
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.SaveUserDataUseCaseImpl
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.ValidateLoginInputUseCase
import com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase.ValidateLoginInputUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object LoginModule {

    @Provides
    fun provideLoginRemoteDataSource(
        recipesServiceApi: RecipesServiceApi
    ): LoginRemoteDataSource {
        return LoginRemoteDataSourceImpl(recipesServiceApi = recipesServiceApi)
    }

    @Provides
    fun provideLoginRepository(
        remoteDataSource: LoginRemoteDataSource,
        localDataSource: DataStoreLocalDataSource,
        dispatcherProvider: DispatcherProvider
    ): LoginRepository {
        return LoginRepositoryImpl(
            remoteDataSource = remoteDataSource,
            localDataSource = localDataSource,
            dispatcherProvider = dispatcherProvider
        )
    }

    @Provides
    fun provideLoginUseCase(
        repository: LoginRepository
    ): LoginUseCase {
        return LoginUseCaseImpl(repository = repository)
    }

    @Provides
    fun provideValidateLoginInputUseCase(): ValidateLoginInputUseCase {
        return ValidateLoginInputUseCaseImpl()
    }

    @Provides
    fun provideGetUserDataUseCase(
        repository: LoginRepository
    ): GetUserDataUseCase {
        return GetUserDataUseCaseImpl(loginRepository = repository)
    }

    @Provides
    fun provideSaveUserDataUseCase(
        repository: LoginRepository
    ): SaveUserDataUseCase {
        return SaveUserDataUseCaseImpl(
            loginRepository = repository
        )
    }

    @Provides
    fun provideRemoveUserDataUseCase(
        repository: LoginRepository
    ): RemoveUserDataUseCase {
        return RemoveUserDataUseCaseImpl(loginRepository = repository)
    }

}