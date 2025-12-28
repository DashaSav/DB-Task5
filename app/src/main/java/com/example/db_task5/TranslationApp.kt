package com.example.db_task5

import android.app.Application
import android.content.Context

class TranslationApp : Application() {

    companion object {
        lateinit var appContext: Context
            private set
    }

    override fun onCreate() {
        super.onCreate()
        appContext = this
    }
}