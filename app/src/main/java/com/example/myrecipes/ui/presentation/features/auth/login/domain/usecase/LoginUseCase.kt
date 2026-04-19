package com.example.myrecipes.ui.presentation.features.auth.login.domain.usecase

import com.example.myrecipes.core.util.ResponseData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.core.util.Task
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.AuthUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.model.TokenResponseModel
import com.example.myrecipes.ui.presentation.features.auth.login.domain.repository.LoginRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


interface LoginUseCase {
    operator fun invoke(parameters: Parameters): Flow<ResponseData<TokenResponseModel>>
    data class Parameters(val authUserRequestModel: AuthUserRequestModel)
}

class LoginUseCaseImpl @Inject constructor(
    private val repository: LoginRepository
): LoginUseCase, Task<LoginUseCase.Parameters, TokenResponseModel>() {
    override suspend fun executeTask(parameters: LoginUseCase.Parameters): ResponseData<TokenResponseModel> {
        return try {
            when(val response = repository.login(parameters.authUserRequestModel)) {
                is ServiceResult.Success -> {
                    ResponseData.Success(response.data)
                }
                is ServiceResult.Error -> {
                    ResponseData.Error(Throwable(response.message))
                }
            }
        } catch (e: Exception) {
            ResponseData.Error(e)
        }
    }
}