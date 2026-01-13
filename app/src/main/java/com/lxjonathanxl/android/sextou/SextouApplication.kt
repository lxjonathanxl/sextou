package com.lxjonathanxl.android.sextou

import android.app.Application

class SextouApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        PartyRepository.initialize(this)
    }
}
