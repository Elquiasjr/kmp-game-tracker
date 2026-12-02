package br.edu.utfpr.kmptracker

import android.app.Application
import br.edu.utfpr.kmptracker.di.initKoin
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger

class KmpTrackerApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        // O Context é usado pelo construtor do banco e pelo AndroidShareService.
        initKoin {
            androidContext(this@KmpTrackerApplication)
            androidLogger()
        }
    }
}
