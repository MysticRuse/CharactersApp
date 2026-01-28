package com.android.mr.charactersapp.data.remote

import com.android.mr.charactersapp.utils.Constants
import retrofit2.http.GET

interface CharacterApi {
    @GET(Constants.ENDPOINT_CHARACTER)
    suspend fun getCharacters(): CharacterResponse
}