package com.app.thepunjabifeast.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.thepunjabifeast.data.BottomBarDestinations
import com.app.thepunjabifeast.data.HomeDestinations
import com.app.thepunjabifeast.data.model.AppUiState
import com.app.thepunjabifeast.data.model.home.CategoryResponse
import com.app.thepunjabifeast.domain.repository.HomeRepository
import com.app.thepunjabifeast.domain.usecase.GetCategoriesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class HomeNavigationEvent {
    data class NavigateTo(val route: String) : HomeNavigationEvent()
}

data class RailUiState(
    val selectedIndex: Int = 0,
    val destinations: List<HomeDestinations> = HomeDestinations.entries,
    val selectedDestination: HomeDestinations = HomeDestinations.PIZZA,
    val railVisible: Boolean = true,
)

data class BottomNavUiState(
    val selectedIndex: Int = 0,
    val destinations: List<BottomBarDestinations> = BottomBarDestinations.entries,
    val selectedDestination: BottomBarDestinations = BottomBarDestinations.CART,
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val apiRepository: HomeRepository,
    private val getCategoriesUseCase: GetCategoriesUseCase,
): ViewModel() {

    private val _categoriesState = MutableStateFlow<AppUiState<CategoryResponse>>(AppUiState.Idle)
    val categoriesState: StateFlow<AppUiState<CategoryResponse>> = _categoriesState.asStateFlow()

    init {
        viewModelScope.launch {
            getCategoriesUseCase()
                .catch { e ->
                    _categoriesState.value = AppUiState.Failure(e)
                }
                .collectLatest { result ->
                    _categoriesState.value = result
                }
        }
    }

    private val _railUiState = MutableStateFlow(RailUiState())
    val railUiState: StateFlow<RailUiState> = _railUiState

    fun onRailDestinationSelected(index: Int, destination: HomeDestinations) {
        _railUiState.update { it.copy(selectedIndex = index, selectedDestination = destination) }
        viewModelScope.launch { _events.emit(HomeNavigationEvent.NavigateTo(destination.route)) }
    }

    private val _bottomUiState = MutableStateFlow(BottomNavUiState())
    val bottomUiState: StateFlow<BottomNavUiState> = _bottomUiState

    fun onBottomNavDestSelected(index: Int, destination: BottomBarDestinations) {
        _bottomUiState.update { it.copy(selectedIndex = index, selectedDestination = destination) }
        viewModelScope.launch { _events.emit(HomeNavigationEvent.NavigateTo(destination.route)) }
    }

    private val _events = MutableSharedFlow<HomeNavigationEvent>()
    val events = _events.asSharedFlow()

    fun onRailToggle() {
        _railUiState.update { state ->
            state.copy(railVisible = !state.railVisible)
        }
    }
}