package com.android.mr.charactersapp.data.remote

import com.google.gson.annotations.SerializedName

data class InfoDto(
    @SerializedName("count")
    val count: Int,
    @SerializedName("pages")
    val pages: Int,
    @SerializedName("next")
    val next: String?,
    @SerializedName("prev")
    val prev: String?
)

/**
 * {
 *   "info": {
 *     "count": 826,
 *     "pages": 42,
 *     "next": "https://rickandmortyapi.com/api/character?page=2",
 *     "prev": null
 *   },
 *   "results": [
 *     // ... character objects
 *   ]
 * }
 */
