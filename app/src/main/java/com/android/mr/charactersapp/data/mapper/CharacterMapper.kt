package com.android.mr.charactersapp.data.mapper

import com.android.mr.charactersapp.data.remote.CharacterDto
import com.android.mr.charactersapp.domain.model.Character

fun CharacterDto.toDomain(): Character {
    return Character(
        id = id,
        name = name,
        image = image,
        status = status,
        species = species,
        url = url
    )
}

fun List<CharacterDto>.toDomainList() : List<Character> {
    return this.map {it.toDomain() }
}
