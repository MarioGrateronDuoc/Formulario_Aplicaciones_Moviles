package com.example.gestiondecompras.navigation

sealed class AppEventNavigation {
    data class NavigateTo(
        val route: Screen,
        val popUpToRoute : Screen? = null,
        val inclusive: Boolean = false,
        val singletop: Boolean = false
    ) : AppEventNavigation()
}

object PopBackStack: AppEventNavigation()

object NavigateUp: AppEventNavigation()