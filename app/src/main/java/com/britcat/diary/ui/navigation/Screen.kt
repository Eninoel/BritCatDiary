package com.britcat.diary.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.InsertChart
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Book
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Sealed class representing all navigation destinations in the app.
 */
sealed class Screen(
    val route: String,
    val titleResId: Int? = null,
    val icon: ImageVector? = null
) {
    // Bottom navigation destinations
    data object Home : Screen(
        route = "home",
        titleResId = com.britcat.diary.R.string.nav_home,
        icon = Icons.Filled.Home
    )

    data object Diary : Screen(
        route = "diary",
        titleResId = com.britcat.diary.R.string.nav_diary,
        icon = Icons.Filled.Book
    )

    data object Statistics : Screen(
        route = "statistics",
        titleResId = com.britcat.diary.R.string.nav_statistics,
        icon = Icons.Filled.InsertChart
    )

    data object Health : Screen(
        route = "health",
        titleResId = com.britcat.diary.R.string.nav_health,
        icon = Icons.Filled.Favorite
    )

    data object Profile : Screen(
        route = "profile",
        titleResId = com.britcat.diary.R.string.nav_profile,
        icon = Icons.Filled.Person
    )

    // Detail screens (not in bottom nav)
    data object AddFeeding : Screen(route = "add_feeding/{catId}") {
        fun createRoute(catId: String) = "add_feeding/$catId"
    }

    data object AddLitter : Screen(route = "add_litter/{catId}") {
        fun createRoute(catId: String) = "add_litter/$catId"
    }

    data object EditEvent : Screen(route = "edit_event/{eventId}") {
        fun createRoute(eventId: String) = "edit_event/$eventId"
    }

    data object CatProfile : Screen(route = "cat_profile/{catId}") {
        fun createRoute(catId: String) = "cat_profile/$catId"
    }

    data object Members : Screen(route = "members/{catId}") {
        fun createRoute(catId: String) = "members/$catId"
    }

    data object Invitation : Screen(route = "invitation/{catId}") {
        fun createRoute(catId: String) = "invitation/$catId"
    }

    data object Weight : Screen(route = "weight/{catId}") {
        fun createRoute(catId: String) = "weight/$catId"
    }

    data object Reminders : Screen(route = "reminders/{catId}") {
        fun createRoute(catId: String) = "reminders/$catId"
    }

    data object Login : Screen(route = "login")

    data object AcceptInvitation : Screen(route = "accept_invite/{code}") {
        fun createRoute(code: String) = "accept_invite/$code"
    }

    companion object {
        /**
         * List of screens shown in the bottom navigation bar.
         */
        val bottomNavItems = listOf(Home, Diary, Statistics, Health, Profile)
    }
}
