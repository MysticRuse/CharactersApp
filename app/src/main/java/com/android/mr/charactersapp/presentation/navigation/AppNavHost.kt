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
import com.android.mr.charactersapp.presentation.characters.CharacterDetailRoute
import com.android.mr.charactersapp.presentation.characters.CharacterListRoute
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
        composable(route = Routes.CharacterList) {
            CharacterListRoute(
                navController = navController)
        }

        composable(
            route = Routes.CharacterDetail,
            arguments = listOf(
                navArgument("characterId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val characterId = backStackEntry.arguments?.getInt("characterId")!!
            CharacterDetailRoute(
                characterId = characterId,
                onBackClick = { navController.popBackStack() }
            )
        }
    }
}
