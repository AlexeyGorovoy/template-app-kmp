plugins {
    alias(libs.plugins.templateapp.kmp.library)
}

// Everything the iOS app may touch has to be listed twice: as an `api` dependency, and as an
// `export` of the framework. Without `export` the classes get an unreadable prefixed name.
val exportedModules = listOf(
    project(":core:common"),
    project(":feature:repolist:logic"),
    project(":feature:repodetail:logic"),
)

kotlin {
    android {
        namespace = "eu.alexxdev.template.shared"
    }

    listOf(iosArm64(), iosSimulatorArm64()).forEach { target ->
        target.binaries.framework {
            baseName = "Shared"
            isStatic = true
            binaryOption("bundleId", "eu.alexxdev.template.shared")
            exportedModules.forEach { export(it) }
        }
    }

    sourceSets {
        commonMain.dependencies {
            exportedModules.forEach { api(it) }
            implementation(project(":core:network"))
            implementation(project(":core:database"))

            // api: the Android app passes a KoinAppDeclaration to initKoin.
            api(libs.koin.core)
        }
        commonTest.dependencies {
            implementation(project(":core:testing"))
            implementation(libs.ktor.client.mock)
        }
    }
}
