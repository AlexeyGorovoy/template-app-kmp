plugins {
    alias(libs.plugins.templateapp.android.library)
    alias(libs.plugins.templateapp.android.compose)
}

android {
    namespace = "eu.alexxdev.template.core.designsystem"
}

dependencies {
    api(libs.coil.compose)
    implementation(libs.coil.network.okhttp)

    api(libs.androidx.compose.material3.adaptive.navigation.suite)
}
