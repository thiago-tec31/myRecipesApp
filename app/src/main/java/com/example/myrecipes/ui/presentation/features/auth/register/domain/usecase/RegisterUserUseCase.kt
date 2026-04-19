package com.example.myrecipes.ui.presentation.features.auth.register.domain.usecase

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ResponseData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.core.util.Task
import com.example.myrecipes.ui.presentation.features.auth.register.domain.model.AddUserRequestModel
import com.example.myrecipes.ui.presentation.features.auth.register.domain.repository.RegisterUserRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface RegisterUserUseCase {
    operator fun invoke(parameters: Parameters): Flow<ResponseData<SimpleResponseModel>>
    data class Parameters(val addUserRequestModel: AddUserRequestModel)
}

class RegisterUserUseCaseImpl @Inject constructor(
    private val registerUserRepository: RegisterUserRepository
): RegisterUserUseCase, Task<RegisterUserUseCase.Parameters, SimpleResponseModel>() {

    override suspend fun executeTask(parameters: RegisterUserUseCase.Parameters): ResponseData<SimpleResponseModel> {
        return try {
            when (val response = registerUserRepository.registerUser(parameters.addUserRequestModel)) {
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