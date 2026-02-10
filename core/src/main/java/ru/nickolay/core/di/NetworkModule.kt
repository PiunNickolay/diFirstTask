package ru.nickolay.core.di

import com.squareup.moshi.KotlinJsonAdapterFactory
import com.squareup.moshi.Moshi
import dagger.Module
import dagger.Provides
import retrofit2.Retrofit
import retrofit2.converter.moshi.MoshiConverterFactory
import ru.nickolay.core.remote.Cats.CatsApi
import ru.nickolay.core.remote.Dogs.DogsApi
import javax.inject.Named
import javax.inject.Singleton

@Module
object NetworkModule {
    private const val BASE_URL_FOR_CATS = "https://cat-fact.herokuapp.com/"
    private const val BASE_URL_FOR_DOGS = "https://dog-api.kinduff.com/api/"

    @Provides
    @Singleton
    @Named("cats")
    fun provideCats(): CatsApi {
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
        return Retrofit.Builder()
            .baseUrl(BASE_URL_FOR_CATS)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(CatsApi::class.java)
    }

    @Provides
    @Singleton
    @Named("dogs")
    fun provideDogs(): DogsApi {
        val moshi = Moshi.Builder()
            .add(KotlinJsonAdapterFactory())
            .build()
        return Retrofit.Builder()
            .baseUrl(BASE_URL_FOR_DOGS)
            .addConverterFactory(MoshiConverterFactory.create(moshi))
            .build()
            .create(DogsApi::class.java)
    }
}