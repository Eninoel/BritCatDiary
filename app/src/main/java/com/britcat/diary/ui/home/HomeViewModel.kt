package com.britcat.diary.ui.home

import androidx.lifecycle.ViewModel
import com.britcat.diary.domain.repository.EventRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

/**
 * ViewModel for the Home screen.
 * Manages the display of quick actions, last feeding indicator, and today's events.
 */
@HiltViewModel
class HomeViewModel @Inject constructor(
    private val eventRepository: EventRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        // TODO: Load active cat profile and today's events (Stage Б)
        _uiState.value = HomeUiState(isLoading = false)
    }
}
