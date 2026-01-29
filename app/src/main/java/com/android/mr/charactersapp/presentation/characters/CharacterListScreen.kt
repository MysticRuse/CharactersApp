package com.android.mr.charactersapp.presentation.characters

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage

import com.android.mr.charactersapp.domain.model.Character

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CharacterListScreen(
    /**viewModel: CharacterViewModel,*/
    state: UiState,
    onCharacterClick: (Character) -> Unit

) {
    //val state by viewModel.state.collectAsState()

    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior()

    // Extract count from state
    val itemCount = when (state) {
        is UiState.Success -> state.items.size
        else -> 0
    }


    Scaffold(
        modifier = Modifier.nestedScroll(scrollBehavior.nestedScrollConnection),
        topBar = {
            TopAppBar(
                title = { Text("Characters - ${itemCount}") },
                scrollBehavior = scrollBehavior
            )
        }
    ) { innerPaddding ->
        Box(modifier = Modifier.padding(innerPaddding)) {
            when (state) {
                is UiState.Loading -> LoadingView()
                is UiState.Success -> CharacterListView(
                    characters = (state as UiState.Success).items,
                    onCharacterClick = onCharacterClick
                )
                is UiState.Error -> ErrorView(
                    message = (state as UiState.Error).message
                )
            }
        }

    }
}

@Composable
fun CharacterListView(
    characters: List<Character>,
    onCharacterClick: (Character) -> Unit
) {
    LazyColumn {
        items(characters) { character ->
            HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
            CharacterRow(
                character = character,
                onClick = { onCharacterClick(character) }
            )
            HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        }
    }
}

@Composable
fun CharacterRow(
    character: Character,
    onClick: (Character) -> Unit
) {

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = { onClick(character) })
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = character.image,
            contentDescription = character.name,
            modifier = Modifier.size(64.dp)
        )

        Spacer(modifier = Modifier.width(16.dp))

        Column(modifier = Modifier.padding(8.dp)) {
            Text(
                text = character.name,
                style = MaterialTheme.typography.titleMedium
            )
            Text(
                text = character.species,
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                text = character.status,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
fun LoadingView() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorView(message: String) {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(text = message)
    }
}
