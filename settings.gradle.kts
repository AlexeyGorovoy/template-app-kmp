pluginManagement {
    includeBuild("build-logic")
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "TemplateAppKmp"

// Android application. The iOS application lives in iosApp/ and is not a Gradle module.
include(":androidApp")

// Multiplatform: the single entry point both applications start the shared code from.
include(":shared")

// Multiplatform
include(":core:common")
include(":core:network")
include(":core:database")
include(":core:testing")

// Android only
include(":core:designsystem")

// Per feature: logic is multiplatform, api and ui are Android only.
include(":feature:repolist:api")
include(":feature:repolist:logic")
include(":feature:repolist:ui")
include(":feature:repodetail:api")
include(":feature:repodetail:logic")
include(":feature:repodetail:ui")
