package com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.usecase

import com.example.myrecipes.core.domain.model.SimpleResponseModel
import com.example.myrecipes.core.util.ResponseData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.core.util.Task
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.repository.UsersConnectionsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface RemoveConnectionUseCase {
    operator fun invoke(parameters: Parameters): Flow<ResponseData<SimpleResponseModel>>
    data class Parameters(val userId: String)
}

class RemoveConnectionUseCaseImpl @Inject constructor(
    private val usersConnectionsRepository: UsersConnectionsRepository
): RemoveConnectionUseCase, Task<RemoveConnectionUseCase.Parameters, SimpleResponseModel>() {
    override suspend fun executeTask(parameters: RemoveConnectionUseCase.Parameters): ResponseData<SimpleResponseModel> {
        return try {
            when (val response = usersConnectionsRepository.removeConnection(parameters.userId)) {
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