package com.example.myrecipes.core.data.remote

import com.example.myrecipes.core.data.remote.requests.http.AddUpdateRecipeRequest
import com.example.myrecipes.core.data.remote.requests.http.AddUserRequest
import com.example.myrecipes.core.data.remote.requests.http.AuthUserRequest
import com.example.myrecipes.core.data.remote.responses.http.RecipesDetailsResponse
import com.example.myrecipes.core.data.remote.responses.http.RecipesResponse
import com.example.myrecipes.core.data.remote.responses.http.SimplesResponse
import com.example.myrecipes.core.data.remote.responses.http.TokenResponse
import com.example.myrecipes.core.data.remote.responses.http.UserResponse

interface RecipesServiceApi {
    suspend fun login(authUserRequest: AuthUserRequest): TokenResponse
    suspend fun register(addUserRequest: AddUserRequest): SimplesResponse
    suspend fun getProfileUser(): UserResponse

    suspend fun getRecipesByUser(category: Int?): List<RecipesResponse>
    suspend fun searchRecipes(nameOrIngredient: String): List<RecipesResponse>
    suspend fun getRecipeById(recipeId: String): RecipesDetailsResponse
    suspend fun addRecipe(addUpdateRecipeRequest: AddUpdateRecipeRequest): SimplesResponse
    suspend fun updateRecipe(recipeId: String, addUpdateRecipeRequest: AddUpdateRecipeRequest): SimplesResponse
    suspend fun deleteRecipe(recipeId: String): SimplesResponse

    suspend fun getUsersConnections(): List<UserResponse>
    suspend fun removeConnection(userId: String): SimplesResponse
}