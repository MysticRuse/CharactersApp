package com.android.mr.charactersapp.presentation.characters

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController

@Composable
fun CharacterListRoute(
    navController: NavHostController
) {

    val viewModel: CharacterViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()

    CharacterListScreen(
        state = state,
        onCharacterClick = { character ->
            navController.navigate("character_detail/${character.id}")
        }
    )
}