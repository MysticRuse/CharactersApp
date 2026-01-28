package com.android.mr.charactersapp.domain.usecases

import com.android.mr.charactersapp.domain.model.Character
import com.android.mr.charactersapp.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject


class GetCharactersUseCase @Inject constructor (
    private val repository: CharacterRepository
) {
    suspend operator fun invoke(): Flow<Result<List<Character>>> {
        return repository.getCharacters()
    }
}