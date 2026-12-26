package com.britcat.diary.ui.home

import androidx.compose.runtime.Immutable

/**
 * UI state for the Home screen.
 */
@Immutable
data class HomeUiState(
    val isLoading: Boolean = true,
    val catName: String = "",
    val lastFeedingTime: Long? = null,
    val lastLitterTime: Long? = null,
    val todayEvents: List<TodayEventItem> = emptyList(),
    val activeCatId: String? = null,
    val error: String? = null
)

/**
 * Represents a single event on the home screen timeline.
 */
@Immutable
data class TodayEventItem(
    val id: String,
    val type: String,
    val title: String,
    val subtitle: String,
    val time: String,
    val iconRes: Int? = null,
    val hasProblems: Boolean = false
)
