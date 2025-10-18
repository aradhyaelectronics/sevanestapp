package `in`.sevanest.sevanestapp

import android.app.Application

class SevanestApplication : Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = DefaultAppContainer(this)
    }
}