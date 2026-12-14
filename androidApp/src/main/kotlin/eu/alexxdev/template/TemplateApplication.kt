package eu.alexxdev.template

import android.app.Application
import eu.alexxdev.template.core.common.AppConfig
import eu.alexxdev.template.shared.initKoin
import org.koin.android.ext.koin.androidContext

class TemplateApplication : Application() {

    override fun onCreate() {
        super.onCreate()
        initKoin(AppConfig(isDebug = BuildConfig.DEBUG)) {
            androidContext(this@TemplateApplication)
        }
    }
}
