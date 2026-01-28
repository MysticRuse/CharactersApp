package com.android.mr.charactersapp.data.remote

import com.google.gson.annotations.SerializedName

data class CharacterResponse(
    @SerializedName("info")
    val info: InfoDto,
    @SerializedName("results")
    val data: List<CharacterDto>
)
