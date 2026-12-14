package com.app.note.viewModels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.app.note.repository.settingsDataStore
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class themeMainViewmodel(val dataStore : settingsDataStore) : ViewModel(){

    val theme = dataStore.readValue("Themes")
        .map { it ?: "Dark" }
        .stateIn(viewModelScope, SharingStarted.Eagerly,null)
}