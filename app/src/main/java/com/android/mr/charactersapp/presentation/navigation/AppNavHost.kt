package com.android.mr.charactersapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.android.mr.charactersapp.presentation.characters.CharacterViewModel
import com.android.mr.charactersapp.presentation.characters.CharacterListScreen
import com.android.mr.charactersapp.presentation.characters.UiState

object Routes {
    const val CharacterList = "character_list"
    const val CharacterDetail = "character_detail/{characterId}"
}

@Composable
fun AppNavHost(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = Routes.CharacterList
    ) {
        composable(Routes.CharacterList) {
            CharacterListRoute(navController)
        }

        composable(
            route = Routes.CharacterDetail,
            arguments = listOf(
                navArgument("characterId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val characterId = backStackEntry.arguments?.getInt("characterId")!!
            CharacterDetailRoute(characterId = characterId)
        }
    }
}

@Composable
fun CharacterListRoute(navController: NavHostController) {
    val viewModel: CharacterViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()

//    CharacterListScreen(
//        state = state,
//        onCharacterClick = { character ->
//            navController.navigate("character_detail/${character.id}")
//        }
//    )
}

@Composable
fun CharacterDetailRoute(characterId: Int) {
    val viewModel: CharacterViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()

//    val character = state.success.firstOrNull { it.id == characterId }
//    if (character != null) {
//        CharacterDetailScreen(character = character)
//    } else {
//        // show loading/error UI
//    }
}


