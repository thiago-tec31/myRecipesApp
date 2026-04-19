package com.example.myrecipes.ui.presentation.features.auth.register.di

import com.example.myrecipes.core.data.remote.RecipesServiceApi
import com.example.myrecipes.core.util.DispatcherProvider
import com.example.myrecipes.ui.presentation.features.auth.register.data.repository.RegisterUserRepositoryImpl
import com.example.myrecipes.ui.presentation.features.auth.register.data.source.RegisterUserRemoteDataSourceImpl
import com.example.myrecipes.ui.presentation.features.auth.register.domain.repository.RegisterUserRepository
import com.example.myrecipes.ui.presentation.features.auth.register.domain.source.RegisterUserRemoteDataSource
import com.example.myrecipes.ui.presentation.features.auth.register.domain.usecase.RegisterUserUseCase
import com.example.myrecipes.ui.presentation.features.auth.register.domain.usecase.RegisterUserUseCaseImpl
import com.example.myrecipes.ui.presentation.features.auth.register.domain.usecase.ValidateRegisterInputUseCase
import com.example.myrecipes.ui.presentation.features.auth.register.domain.usecase.ValidateRegisterInputUseCaseImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RegisterUserModule {

    @Provides
    @Singleton
    fun provideRegisterUserDataSource(
        recipesServiceApi: RecipesServiceApi
    ): RegisterUserRemoteDataSource {
        return RegisterUserRemoteDataSourceImpl(recipesServiceApi = recipesServiceApi)
    }

    @Provides
    @Singleton
    fun provideRegisterUserRepository(
        registerUserRemoteDataSource: RegisterUserRemoteDataSource,
        dispatcherProvider: DispatcherProvider
    ): RegisterUserRepository {
        return RegisterUserRepositoryImpl(
            remoteDataSource = registerUserRemoteDataSource,
            dispatcherProvider = dispatcherProvider
        )
    }

    @Provides
    @Singleton
    fun provideRegisterUserUseCase(
        registerUserRepository: RegisterUserRepository
    ): RegisterUserUseCase {
        return RegisterUserUseCaseImpl(
            registerUserRepository = registerUserRepository
        )
    }

    @Provides
    @Singleton
    fun provideValidateRegisterInputUseCase(
    ): ValidateRegisterInputUseCase {
        return ValidateRegisterInputUseCaseImpl()
    }

}