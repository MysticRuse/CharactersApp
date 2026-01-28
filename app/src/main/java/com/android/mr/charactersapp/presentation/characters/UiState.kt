package com.android.mr.charactersapp.presentation.characters

import com.android.mr.charactersapp.domain.model.Character

sealed class UiState {
    object Loading : UiState()
    data class Success(val items: List<Character>) : UiState()
    data class Error(val message: String) : UiState()
}