package com.app.thepunjabifeast.network

import com.app.thepunjabifeast.data.model.home.CategoryResponse
import com.app.thepunjabifeast.data.model.SignInRequest
import com.app.thepunjabifeast.data.model.SignInResponse
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {

    @POST("auth/login")
    suspend fun signIn(@Body request: SignInRequest): SignInResponse

    // https://dummyjson.com/recipes?sortBy=name&order=asc
    @GET("tag/Pakistani")
    suspend fun getCategories(): CategoryResponse

    @GET("https://dummyjson.com/recipes/1")
    suspend fun getCategoryById(
        @Query("id") id: Int,
    ): CategoryResponse

}