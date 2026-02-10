package ru.nickolay.difirsttask.di

import dagger.Component
import ru.nickolay.core.di.NetworkModule
import ru.nickolay.home.ApiRepository
import javax.inject.Singleton

@Singleton
@Component(modules = [NetworkModule::class])
interface AppComponent {
    fun inject(apiRepository: ApiRepository)
}