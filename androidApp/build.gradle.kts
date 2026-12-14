plugins {
    alias(libs.plugins.templateapp.android.application)
    alias(libs.plugins.templateapp.android.compose)
}

android {
    namespace = "eu.alexxdev.template"

    defaultConfig {
        // Differs from the original TemplateApp, so both can be installed side by side.
        applicationId = "eu.alexxdev.template.kmp"
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        buildConfig = true
    }

    buildTypes {
        release {
            optimization {
                enable = true
            }
        }
    }
}

dependencies {
    implementation(project(":shared"))

    implementation(project(":feature:repolist:api"))
    implementation(project(":feature:repolist:ui"))

    implementation(project(":feature:repodetail:api"))
    implementation(project(":feature:repodetail:ui"))

    implementation(project(":core:designsystem"))

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.navigation3.runtime)
    implementation(libs.androidx.navigation3.ui)
    implementation(libs.androidx.lifecycle.viewmodel.navigation3)
    implementation(libs.koin.android)
}
