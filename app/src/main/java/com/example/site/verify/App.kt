package com.example.site.verify

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("site-worker-check", "engine ready=$ok ($message)") }
    }
}
