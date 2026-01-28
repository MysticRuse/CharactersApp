package com.android.mr.charactersapp.domain.model

data class Character(
    val id: Int,
    val name: String,
    val image: String,
    val status: String,
    val species: String,
    val url: String,
)