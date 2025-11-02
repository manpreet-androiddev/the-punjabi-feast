package com.app.thepunjabifeast.domain.repository

import com.app.thepunjabifeast.data.model.home.CategoryResponse

interface HomeRepository {
    suspend fun getCategories(): CategoryResponse
    suspend fun getCategoryById(id: Int): CategoryResponse
}
