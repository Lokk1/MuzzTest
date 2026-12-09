package org.alevshuk.muzztest.di

import org.koin.core.annotation.ComponentScan
import org.koin.core.annotation.Module

@Module(includes = [DatabaseModule::class])
@ComponentScan("org.alevshuk.muzztest")
class AppModule
