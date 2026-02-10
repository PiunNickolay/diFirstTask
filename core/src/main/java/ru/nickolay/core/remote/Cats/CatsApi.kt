package ru.nickolay.core.remote.Cats

import retrofit2.http.GET

interface CatsApi {
    @GET("facts")
    suspend fun getCats(): CatsResponse
}