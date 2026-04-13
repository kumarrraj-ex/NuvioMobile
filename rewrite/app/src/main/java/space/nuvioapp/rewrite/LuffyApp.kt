package space.nuvioapp.rewrite

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp
class LuffyApp : Application() {
    override fun onCreate() {
        super.onCreate()
    }
}
