package com.example.randommemes.repo
import com.example.randommemes.API.MemeAPI
import com.example.randommemes.responses.MemeX
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class MemeRepo @Inject constructor(private val api: MemeAPI) {
    suspend fun getMeme(): MemeX {
        return api.getMeme()
    }
    // New function that calls the updated API endpoint
    suspend fun getMemes(count: Int): List<MemeX> {
        return api.getMemes(count).memes
    }
}
