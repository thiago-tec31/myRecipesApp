package com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.usecase

import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.ResponseData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.core.util.Task
import com.example.myrecipes.ui.presentation.features.users.usersconnections.domain.repository.UsersConnectionsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetUsersConnectionsUseCase {
    operator fun invoke(parameters: Unit = Unit): Flow<ResponseData<List<UserResponseModel>>>
}

class GetUsersConnectionsUseCaseImpl @Inject constructor(
    private val usersConnectionsRepository: UsersConnectionsRepository
): GetUsersConnectionsUseCase, Task<Unit, List<UserResponseModel>>() {
    override suspend fun executeTask(parameters: Unit): ResponseData<List<UserResponseModel>> {
        return try {
            when (val response = usersConnectionsRepository.getUsersConnections()) {
                is ServiceResult.Success -> {
                    if (response.data.isEmpty()) {
                        ResponseData.Empty
                    } else {
                        ResponseData.Success(response.data)
                    }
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