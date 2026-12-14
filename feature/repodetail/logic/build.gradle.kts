plugins {
    alias(libs.plugins.templateapp.feature.logic)
}

kotlin {
    android {
        namespace = "eu.alexxdev.template.feature.repodetail.logic"
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:network"))
        }
        commonTest.dependencies {
            implementation(libs.ktor.client.mock)
        }
    }
}
