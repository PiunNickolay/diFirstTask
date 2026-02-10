package ru.nickolay.difirsttask

import android.app.Application
import ru.nickolay.difirsttask.di.AppComponent

class App: Application() {
    lateinit var appComponent: AppComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.create()
    }
}