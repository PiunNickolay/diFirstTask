package ru.nickolay.core.remote.Dogs

import retrofit2.http.GET

interface DogsApi {
    @GET("facts")
    suspend fun getDogs(): DogsResponse
}