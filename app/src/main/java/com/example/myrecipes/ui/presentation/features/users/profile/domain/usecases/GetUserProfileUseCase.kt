package com.example.myrecipes.ui.presentation.features.users.profile.domain.usecases

import com.example.myrecipes.core.domain.model.UserResponseModel
import com.example.myrecipes.core.util.ResponseData
import com.example.myrecipes.core.util.ServiceResult
import com.example.myrecipes.core.util.Task
import com.example.myrecipes.ui.presentation.features.users.profile.domain.repository.GetUserProfileRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

interface GetUserProfileUseCase {
    operator fun invoke(parameters: Unit = Unit): Flow<ResponseData<UserResponseModel>>

}

class GetUserProfileUseCaseImpl @Inject constructor(
    private val getUserProfileRepository: GetUserProfileRepository
) : GetUserProfileUseCase, Task<Unit, UserResponseModel>() {
    override suspend fun executeTask(parameters: Unit): ResponseData<UserResponseModel> {
        return try {
            when (val response = getUserProfileRepository.getUserProfile()) {
                is ServiceResult.Success -> ResponseData.Success(response.data)
                is ServiceResult.Error -> ResponseData.Error(Throwable(response.message))
            }
        } catch (e: Exception) {
            return ResponseData.Error(e)
        }
    }
}