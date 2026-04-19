package com.example.myrecipes.core.data.remote

import com.example.myrecipes.core.data.remote.requests.http.AddUpdateRecipeRequest
import com.example.myrecipes.core.data.remote.requests.http.AddUserRequest
import com.example.myrecipes.core.data.remote.requests.http.AuthUserRequest
import com.example.myrecipes.core.data.remote.responses.http.RecipesDetailsResponse
import com.example.myrecipes.core.data.remote.responses.http.RecipesResponse
import com.example.myrecipes.core.data.remote.responses.http.SimplesResponse
import com.example.myrecipes.core.data.remote.responses.http.TokenResponse
import com.example.myrecipes.core.data.remote.responses.http.UserResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.parameter
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.contentType
import javax.inject.Inject

class RecipesServicesApiImpl @Inject constructor(
    private val client: HttpClient
): RecipesServiceApi {

    override suspend fun login(authUserRequest: AuthUserRequest): TokenResponse {
        val response = client.post("users/login") {
            contentType(ContentType.Application.Json)
            setBody(authUserRequest)
        }
        return response.body()
    }

    override suspend fun register(addUserRequest: AddUserRequest): SimplesResponse {
        val response = client.post("users/register") {
            contentType(ContentType.Application.Json)
            setBody(addUserRequest)
        }
        return response.body()
    }

    override suspend fun getProfileUser(): UserResponse {
        val response = client.get("users/profile") {
            contentType(ContentType.Application.Json)
        }
        return response.body()
    }

    override suspend fun getRecipesByUser(category: Int?): List<RecipesResponse> {
        val response = client.get("recipes") {
            contentType(ContentType.Application.Json)
            category?.let { parameter("category", it) }
        }
        return response.body()
    }

    override suspend fun searchRecipes(nameOrIngredient: String): List<RecipesResponse> {
        val response = client.get("recipes/search") {
            contentType(ContentType.Application.Json)
            parameter("nameOrIngredient", nameOrIngredient)
        }
        return response.body()
    }

    override suspend fun getRecipeById(recipeId: String): RecipesDetailsResponse {
        val response = client.get("recipes/${recipeId}") {
            contentType(ContentType.Application.Json)
        }
        return response.body()
    }

    override suspend fun addRecipe(addUpdateRecipeRequest: AddUpdateRecipeRequest): SimplesResponse {
        val response = client.post("recipes") {
            contentType(ContentType.Application.Json)
            setBody(addUpdateRecipeRequest)
        }
        return response.body()
    }

    override suspend fun updateRecipe(
        recipeId: String,
        addUpdateRecipeRequest: AddUpdateRecipeRequest
    ): SimplesResponse {
        val response = client.put("recipes/${recipeId}") {
            contentType(ContentType.Application.Json)
            setBody(addUpdateRecipeRequest)
        }
        return response.body()
    }

    override suspend fun deleteRecipe(recipeId: String): SimplesResponse {
        val response = client.delete("recipes/${recipeId}") {
            contentType(ContentType.Application.Json)
        }
        return response.body()
    }

    override suspend fun getUsersConnections(): List<UserResponse> {
        val response = client.get("users-connections") {
            contentType(ContentType.Application.Json)
        }
        return response.body()
    }

    override suspend fun removeConnection(userId: String): SimplesResponse {
        val response = client.delete("users-connections/${userId}") {
            contentType(ContentType.Application.Json)
        }
        return response.body()
    }
}