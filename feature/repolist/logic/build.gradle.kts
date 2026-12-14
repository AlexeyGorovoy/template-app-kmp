plugins {
    alias(libs.plugins.templateapp.feature.logic)
}

kotlin {
    android {
        namespace = "eu.alexxdev.template.feature.repolist.logic"
    }

    sourceSets {
        commonMain.dependencies {
            implementation(project(":core:network"))
            implementation(project(":core:database"))
        }
        commonTest.dependencies {
            implementation(libs.ktor.client.mock)
        }
    }
}
