package com.app.thepunjabifeast.domain.usecase

import com.app.thepunjabifeast.data.model.AppUiState
import com.app.thepunjabifeast.data.model.home.CategoryResponse
import com.app.thepunjabifeast.domain.repository.HomeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetCategoriesUseCase @Inject constructor(
    private val repository: HomeRepository
) {
    /**
     * Emits Loading -> Success(CategoryResponse) OR Failure(Exception).
     * The caller can `shareIn` or collect as needed.
     */
    operator fun invoke(): Flow<AppUiState<CategoryResponse>> = flow {
        emit(AppUiState.Loading)
        try {
            val categories = repository.getCategories()
            emit(AppUiState.Success(categories))
        } catch (e: Exception) {
            emit(AppUiState.Failure(e))
        }
    }
}
