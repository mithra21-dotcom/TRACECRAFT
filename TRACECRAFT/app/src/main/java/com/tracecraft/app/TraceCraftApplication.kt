package com.tracecraft.app

import android.app.Application
import com.tracecraft.app.di.AppContainer

class TraceCraftApplication : Application() {
    val container: AppContainer by lazy(LazyThreadSafetyMode.SYNCHRONIZED) {
        AppContainer(this)
    }
}
