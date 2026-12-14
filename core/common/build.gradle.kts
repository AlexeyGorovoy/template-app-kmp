plugins {
    alias(libs.plugins.templateapp.kmp.library)
}

kotlin {
    android {
        namespace = "eu.alexxdev.template.core.common"
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.coroutines.core)
            api(libs.kermit)
            implementation(libs.koin.core)
        }
        androidMain.dependencies {
            // Provides Dispatchers.Main on Android.
            implementation(libs.kotlinx.coroutines.android)
        }
    }
}
