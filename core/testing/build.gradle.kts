plugins {
    alias(libs.plugins.templateapp.kmp.library)
}

kotlin {
    android {
        namespace = "eu.alexxdev.template.core.testing"
    }

    sourceSets {
        commonMain.dependencies {
            api(libs.kotlinx.coroutines.test)
            api(libs.turbine)
        }
    }
}
