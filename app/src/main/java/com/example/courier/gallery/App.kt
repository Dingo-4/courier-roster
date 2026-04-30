package com.example.courier.gallery

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("courier-roster", "engine ready=$ok ($message)") }
    }
}
