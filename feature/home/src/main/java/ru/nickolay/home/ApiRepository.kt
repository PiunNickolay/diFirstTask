package ru.nickolay.home

import ru.nickolay.core.remote.Cats.CatsApi
import ru.nickolay.core.remote.Dogs.DogsApi
import javax.inject.Inject
import javax.inject.Named

class ApiRepository @Inject constructor(
    @Named("cats") private val catsApi: CatsApi,
    @Named("dogs") private val dogsApi: DogsApi
){
    suspend fun doRequest() {
        val catsFacts = catsApi.getCats()
        val dogsFacts = dogsApi.getDogs()
    }
}