plugins {
    alias(libs.plugins.templateapp.kmp.library)
}

kotlin {
    android {
        namespace = "eu.alexxdev.template.core.network"
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:common"))

            api(libs.ktor.client.core)
            implementation(libs.ktor.client.content.negotiation)
            implementation(libs.ktor.client.logging)
            implementation(libs.ktor.serialization.kotlinx.json)
            implementation(libs.koin.core)
        }
        androidMain.dependencies {
            implementation(libs.ktor.client.okhttp)
        }
        iosMain.dependencies {
            implementation(libs.ktor.client.darwin)
        }
    }
}
