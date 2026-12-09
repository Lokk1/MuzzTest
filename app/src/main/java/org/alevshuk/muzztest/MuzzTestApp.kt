package org.alevshuk.muzztest

import android.app.Application
import org.alevshuk.muzztest.di.AppModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.ksp.generated.module

class MuzzTestApp : Application() {

    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@MuzzTestApp)
            modules(AppModule().module)
        }
    }
}
