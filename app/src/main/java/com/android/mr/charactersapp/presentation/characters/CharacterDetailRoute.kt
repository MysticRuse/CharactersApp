package com.android.mr.charactersapp.presentation.characters

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun CharacterDetailRoute(
    characterId: Int,
    onBackClick: () -> Unit
) {
    val viewModel: CharacterViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()

    val character = (state as? UiState.Success)
            ?.items
            ?.firstOrNull { it.id == characterId}

    when {
        character != null -> {
            CharacterDetailScreen(
                character = character,
                onBackClick = onBackClick
            )
        }
        state is UiState.Loading -> {
            // Loading UI
        }
        state is UiState.Error -> {
            // error UI
        }
    }
}