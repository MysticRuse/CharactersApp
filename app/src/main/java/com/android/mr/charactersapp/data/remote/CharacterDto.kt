package com.android.mr.charactersapp.data.remote

data class CharacterDto(
    val id : Int,
    val name: String,
    val image: String,
    val status: String,
    val species: String,
    val url: String
)
