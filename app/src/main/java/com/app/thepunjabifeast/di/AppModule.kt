package com.app.thepunjabifeast.di

import android.content.Context
import android.net.ConnectivityManager
import com.app.thepunjabifeast.data.repository.HomeRepositoryImpl
import com.app.thepunjabifeast.domain.repository.HomeRepository
import com.app.thepunjabifeast.domain.usecase.GetCategoriesUseCase
import com.app.thepunjabifeast.network.ApiService
import com.app.thepunjabifeast.helpers.AndroidConnectivityObserver
import com.app.thepunjabifeast.helpers.ConnectivityObserver
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

   /*
   multiple implementations
   @Provides
    @Singleton
    @Named("hello1")
    fun providesString1() = "Hello 1"

    @Provides
    @Singleton
    @Named("hello2")
    fun providesString2() = "Hello 2"

    //usage
     @Provides
    @Singleton
    fun provideCredentialManager(
     @ApplicationContext context: Context,
     @Named("hello1") hello1: String
    ):  CredentialManager = CredentialManager.create(context)
    */

    @Singleton
    @Provides
    fun provideHomeRepository(apiService: ApiService): HomeRepository = HomeRepositoryImpl(apiService)

    @Singleton
    @Provides
    fun provideGetCategoriesUseCase(homeRepository: HomeRepository): GetCategoriesUseCase = GetCategoriesUseCase(homeRepository)

    @Provides
    @Singleton
    fun provideConnectivityManager(
        @ApplicationContext context: Context
    ): ConnectivityManager {
        return context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    }

    @Provides
    @Singleton
    fun provideConnectivityHelper(
        @ApplicationContext context: Context,
        connectivityManager: ConnectivityManager
    ): ConnectivityObserver {
        return AndroidConnectivityObserver(context, connectivityManager)
    }

}