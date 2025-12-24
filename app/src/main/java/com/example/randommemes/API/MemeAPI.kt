package com.example.randommemes.API

import com.example.randommemes.responses.MemeX
import retrofit2.http.GET

// Create a new data class for the list response
data class MemeListResponse(val memes: List<MemeX>)

interface MemeAPI {
    // Keep the old one if you need it elsewhere
    @GET("gimme")
    suspend fun getMeme(): MemeX

    // New function to get a list of memes
    @GET("gimme/{count}")
    suspend fun getMemes(@retrofit2.http.Path("count") count: Int): MemeListResponse
}
