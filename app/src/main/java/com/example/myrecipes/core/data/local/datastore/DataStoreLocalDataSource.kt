package com.example.myrecipes.core.data.local.datastore

import com.example.myrecipes.core.domain.model.UserData
import kotlinx.coroutines.flow.Flow

interface DataStoreLocalDataSource {
    fun getData(): Flow<UserData>
    suspend fun saveData(token: String, userName: String)
    suspend fun clearAll()
}