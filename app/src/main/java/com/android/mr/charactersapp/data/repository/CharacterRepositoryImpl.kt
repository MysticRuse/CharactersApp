package com.android.mr.charactersapp.data.repository

import com.android.mr.charactersapp.data.mapper.toDomainList
import com.android.mr.charactersapp.data.remote.CharacterApi
import com.android.mr.charactersapp.domain.model.Character
import com.android.mr.charactersapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(
    private val characterApi: CharacterApi) : CharacterRepository {

    override suspend fun getCharacters(): Flow<Result<List<Character>>> = flow {
        try {
            val response = characterApi.getCharacters()
            val characters = response.data.toDomainList()
            emit(Result.success(characters))
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }
}