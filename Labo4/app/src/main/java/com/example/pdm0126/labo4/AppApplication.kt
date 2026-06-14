package com.example.pdm0126.labo4


import android.app.Application

class AppApplication : Application() {
    lateinit var appProvider: AppProvider

    override fun onCreate() {
        super.onCreate()
        appProvider = AppProvider(this)
    }
}