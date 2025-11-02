package com.app.thepunjabifeast.data.repository

import com.app.thepunjabifeast.data.model.home.CategoryResponse
import com.app.thepunjabifeast.domain.repository.HomeRepository
import com.app.thepunjabifeast.network.ApiService
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class HomeRepositoryImpl @Inject constructor(
    private val api: ApiService // your retrofit service
) : HomeRepository {

    override suspend fun getCategories(): CategoryResponse {
        return api.getCategories()
    }

    override suspend fun getCategoryById(id: Int): CategoryResponse = api.getCategoryById(id)
}