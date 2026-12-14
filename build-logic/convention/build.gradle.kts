plugins {
    `kotlin-dsl`
}

group = "eu.alexxdev.template.buildlogic"

dependencies {
    compileOnly(libs.android.gradlePlugin)
    compileOnly(libs.kotlin.gradlePlugin)
}

gradlePlugin {
    plugins {
        register("androidApplication") {
            id = "templateapp.android.application"
            implementationClass = "AndroidApplicationConventionPlugin"
        }
        register("androidLibrary") {
            id = "templateapp.android.library"
            implementationClass = "AndroidLibraryConventionPlugin"
        }
        register("androidCompose") {
            id = "templateapp.android.compose"
            implementationClass = "AndroidComposeConventionPlugin"
        }
        register("kmpLibrary") {
            id = "templateapp.kmp.library"
            implementationClass = "KmpLibraryConventionPlugin"
        }
        register("featureApi") {
            id = "templateapp.feature.api"
            implementationClass = "FeatureApiConventionPlugin"
        }
        register("featureLogic") {
            id = "templateapp.feature.logic"
            implementationClass = "FeatureLogicConventionPlugin"
        }
        register("featureUi") {
            id = "templateapp.feature.ui"
            implementationClass = "FeatureUiConventionPlugin"
        }
    }
}
