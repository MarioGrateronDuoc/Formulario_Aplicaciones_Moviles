package com.example.gestiondecompras.viewmodel

import androidx.lifecycle.ViewModel
import com.example.gestiondecompras.navigation.AppEventNavigation
import com.example.gestiondecompras.navigation.Screen
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainViewModel : ViewModel() {

    private val _navigationEvents = MutableSharedFlow<AppEventNavigation>()

    val AppEventNavigation: SharedFlow<AppEventNavigation> = _navigationEvents.asSharedFlow()

    fun navigateTo(screen: Screen) {
        coroutineScope(Dispatchers.Main).launch {
            _navigationEvents.emit(AppEventNavigation.NavigateTo(route = screen))
        }
    }


}
