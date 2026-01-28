package com.android.mr.charactersapp.domain.repository

import com.android.mr.charactersapp.domain.model.Character
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {

    suspend fun getCharacters(): Flow<Result<List<Character>>>
}